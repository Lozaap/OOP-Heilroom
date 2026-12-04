/*
 * Miguel Lozano Pinilla
 * Game.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model;

import com.miguellozano.heirloom.model.action.Action;
import com.miguellozano.heirloom.model.action.AttackAction;
import com.miguellozano.heirloom.model.action.MoveAction;
import com.miguellozano.heirloom.model.action.UseItemAction;
import com.miguellozano.heirloom.model.action.WaitAction;
import com.miguellozano.heirloom.model.creature.Hero;
import com.miguellozano.heirloom.model.creature.Monster;
import com.miguellozano.heirloom.model.dungeon.FieldOfView;
import com.miguellozano.heirloom.model.dungeon.Level;
import com.miguellozano.heirloom.model.dungeon.LevelGenerator;
import com.miguellozano.heirloom.model.geometry.Direction;
import com.miguellozano.heirloom.model.geometry.Position;
import com.miguellozano.heirloom.model.item.Item;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.function.IntFunction;

/**
 * Entry point to the model. It keeps the state of a game, plays its turns and notifies its
 * observers after every change: the controller drives it through its commands and the view
 * reads it through its queries.
 */
public final class Game implements World {

    private static final int FIRST_DEPTH = 1;
    private static final int REGENERATION_INTERVAL = 6;
    private static final int REGENERATION_AMOUNT = 1;

    private final Random random;
    private final IntFunction<Level> levelFactory;
    private final MessageLog messageLog = new MessageLog();
    private final List<GameObserver> observers = new ArrayList<>();
    private Level level;
    private Hero hero;
    private Set<Position> visiblePositions = Set.of();
    private GameState state = GameState.PLAYING;
    private int turn = 0;

    /**
     * Creates a game whose levels are generated at random.
     */
    public Game(Random random) {
        this(random, new LevelGenerator(random)::newLevel);
    }

    /**
     * Creates a game that takes each level from a factory, which receives its depth.
     */
    public Game(Random random, IntFunction<Level> levelFactory) {
        this.random = random;
        this.levelFactory = levelFactory;
        start();
    }

    /**
     * Registers an observer to be notified after every change.
     */
    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

    /**
     * Moves the hero one step in a direction, attacking the monster standing there, if any.
     */
    public void moveHero(Direction direction) {
        playTurn(heroActionTowards(direction));
    }

    /**
     * Lets one turn go by, which gives the hero some time to recover.
     */
    public void rest() {
        playTurn(new WaitAction());
    }

    /**
     * Uses the item kept in an inventory slot, counting from zero.
     */
    public void useItem(int slot) {
        playTurn(new UseItemAction(hero, slot));
    }

    /**
     * Takes the stairs down to the next level, as long as the hero stands on them.
     */
    public void descendStairs() {
        if (isPlaying() && level.hasStairsAt(hero.position())) {
            enterLevel(level.depth() + 1);
            notifyObservers();
        }
    }

    /**
     * Starts a new game, as long as the current one is over.
     */
    public void restart() {
        if (!isPlaying()) {
            start();
            notifyObservers();
        }
    }

    /**
     * Returns the level that the hero is exploring.
     */
    public Level level() {
        return level;
    }

    /**
     * Returns the stage of the game.
     */
    public GameState state() {
        return state;
    }

    /**
     * Tells whether the game is still being played.
     */
    public boolean isPlaying() {
        return state == GameState.PLAYING;
    }

    /**
     * Returns up to the given number of latest messages, the oldest first.
     */
    public List<String> latestMessages(int count) {
        return messageLog.latestMessages(count);
    }

    /**
     * Returns the hero.
     */
    @Override
    public Hero hero() {
        return hero;
    }

    /**
     * Returns the source of every random decision of the game.
     */
    @Override
    public Random random() {
        return random;
    }

    /**
     * Tells whether a position is walkable and neither the hero nor a monster stands on it.
     */
    @Override
    public boolean isFree(Position position) {
        return level.isWalkable(position) && level.monsterAt(position).isEmpty() &&
                !hero.position().equals(position);
    }

    /**
     * Tells whether a position lies within the current field of view of the hero.
     */
    @Override
    public boolean isVisible(Position position) {
        return visiblePositions.contains(position);
    }

    /**
     * Returns the item lying at a position of the current level, if any.
     */
    @Override
    public Optional<Item> itemAt(Position position) {
        return level.itemAt(position);
    }

    /**
     * Returns the visible monster closest to the hero, if any.
     */
    @Override
    public Optional<Monster> nearestVisibleMonster() {
        return level.monsters().stream()
                .filter(monster -> isVisible(monster.position()))
                .min(Comparator.comparingInt(
                        monster -> monster.position().distanceTo(hero.position())));
    }

    /**
     * Returns a random free position of the current level.
     */
    @Override
    public Position randomFreePosition() {
        List<Position> freePositions = level.positions().stream()
                .filter(this::isFree)
                .toList();

        return freePositions.get(random.nextInt(freePositions.size()));
    }

    /**
     * Removes the item lying at a position of the current level.
     */
    @Override
    public void removeItemAt(Position position) {
        level.removeItemAt(position);
    }

    /**
     * Removes a monster from the current level.
     */
    @Override
    public void removeMonster(Monster monster) {
        level.removeMonster(monster);
    }

    /**
     * Adds a message to the log.
     */
    @Override
    public void log(String message) {
        messageLog.add(message);
    }

    /**
     * Ends the game with the hero's victory.
     */
    @Override
    public void declareVictory() {
        state = GameState.WON;
    }

    /**
     * Ends the game with the hero's defeat.
     */
    @Override
    public void declareDefeat() {
        state = GameState.LOST;
    }

    /**
     * Sets up a new game, with a brand new hero at the entrance of the first level.
     */
    private void start() {
        level = levelFactory.apply(FIRST_DEPTH);
        hero = new Hero(level.entrance());
        state = GameState.PLAYING;
        turn = 0;
        messageLog.clear();
        log("your family's heirloom lies at depth " + LevelGenerator.FINAL_DEPTH +
                ". Go and claim it!");
        updateFieldOfView();
    }

    /**
     * Takes the hero to the entrance of a new level of the given depth.
     */
    private void enterLevel(int depth) {
        level = levelFactory.apply(depth);
        hero.moveTo(level.entrance(), this);
        log("you descend to depth " + depth + ".");
        if (depth == LevelGenerator.FINAL_DEPTH) {
            log("a chill runs down your spine: the crypt keeper is near.");
        }
        updateFieldOfView();
    }

    /**
     * Returns what the hero does when stepping in a direction: attacking the monster that
     * stands there or, if there is none, moving.
     */
    private Action heroActionTowards(Direction direction) {
        Position destination = hero.position().neighbor(direction);

        return level.monsterAt(destination)
                .<Action>map(monster -> new AttackAction(hero, monster))
                .orElseGet(() -> new MoveAction(hero, direction));
    }

    /**
     * Plays a whole turn, unless the game is over or the hero's action is not possible: the
     * hero acts, then every monster does, and finally the hero recovers a little.
     */
    private void playTurn(Action heroAction) {
        if (isPlaying() && heroAction.isPossible(this)) {
            heroAction.perform(this);
            updateFieldOfView();
            playMonsterTurns();
            regenerateHero();
            notifyObservers();
        }
    }

    /**
     * Lets every monster act in turn, for as long as the game goes on.
     */
    private void playMonsterTurns() {
        for (Monster monster : List.copyOf(level.monsters())) {
            if (isPlaying()) {
                performIfPossible(monster.nextAction(this));
            }
        }
    }

    /**
     * Carries out an action, as long as it is possible.
     */
    private void performIfPossible(Action action) {
        if (action.isPossible(this)) {
            action.perform(this);
        }
    }

    /**
     * Counts the turn and, every few turns, restores a little of the hero's health.
     */
    private void regenerateHero() {
        turn++;
        if (turn % REGENERATION_INTERVAL == 0) {
            hero.heal(REGENERATION_AMOUNT);
        }
    }

    /**
     * Works out what the hero sees from its position and remembers it as explored.
     */
    private void updateFieldOfView() {
        visiblePositions = FieldOfView.visiblePositions(hero.position(), level);
        level.markExplored(visiblePositions);
    }

    /**
     * Tells every observer that the game has changed.
     */
    private void notifyObservers() {
        for (GameObserver observer : observers) {
            observer.update();
        }
    }
}
