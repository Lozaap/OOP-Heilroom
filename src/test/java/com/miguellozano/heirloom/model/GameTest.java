/*
 * Miguel Lozano Pinilla
 * GameTest.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model;

import com.miguellozano.heirloom.model.creature.Hero;
import com.miguellozano.heirloom.model.creature.Monster;
import com.miguellozano.heirloom.model.creature.MonsterType;
import com.miguellozano.heirloom.model.geometry.Direction;
import com.miguellozano.heirloom.model.geometry.Position;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of the turn sequence and the rules of the game.
 */
class GameTest {

    private static final int MAXIMUM_TURNS = 100;
    private static final int SECOND_DEPTH = 2;
    private static final int TURNS_PLAYED = 3;

    /**
     * Checks that the hero moves into free cells.
     */
    @Test
    void moveIntoFreeCells() {
        Game game = AsciiLevels.game("#@.#");

        game.moveHero(Direction.EAST);
        assertEquals(new Position(2, 0), game.hero().position());
    }

    /**
     * Checks that walking into a wall does nothing, not even spend the turn.
     */
    @Test
    void stopAtWallsWithoutSpendingTheTurn() {
        Game game = AsciiLevels.game("#@r#");
        Hero hero = game.hero();

        game.moveHero(Direction.WEST);
        assertEquals(new Position(1, 0), hero.position());
        assertEquals(hero.stats().maxHealth(), hero.health());
    }

    /**
     * Checks that walking into a monster attacks it instead of moving.
     */
    @Test
    void attackByWalkingIntoMonsters() {
        Game game = AsciiLevels.game("#@o#");
        Monster orc = game.level().monsters().getFirst();
        int damage = game.hero().stats().attack() - orc.stats().defense();

        game.moveHero(Direction.EAST);
        assertEquals(orc.stats().maxHealth() - damage, orc.health());
        assertEquals(new Position(1, 0), game.hero().position());
    }

    /**
     * Checks that killing a monster removes it and rewards the hero with experience.
     */
    @Test
    void rewardKillsWithExperience() {
        Game game = AsciiLevels.game("#@r#");

        for (int i = 0; (i < MAXIMUM_TURNS) && !game.level().monsters().isEmpty(); i++) {
            game.moveHero(Direction.EAST);
        }
        assertTrue(game.level().monsters().isEmpty());
        assertEquals(MonsterType.RAT.experience(), game.hero().experience());
    }

    /**
     * Checks that taking the stairs leads to the entrance of a deeper level.
     */
    @Test
    void descendTheStairs() {
        Game game = AsciiLevels.game("#@>#");

        game.moveHero(Direction.EAST);
        game.descendStairs();
        assertEquals(SECOND_DEPTH, game.level().depth());
        assertEquals(game.level().entrance(), game.hero().position());
    }

    /**
     * Checks that the stairs can only be taken while standing on them.
     */
    @Test
    void ignoreStairsFarAway() {
        Game game = AsciiLevels.game("#@.>#");

        game.descendStairs();
        assertEquals(1, game.level().depth());
    }

    /**
     * Checks that the game is lost once the hero runs out of health.
     */
    @Test
    void loseWhenTheHeroDies() {
        Game game = AsciiLevels.game("#@o#");

        restUntilTheEnd(game);
        assertEquals(GameState.LOST, game.state());
    }

    /**
     * Checks that defeating the crypt keeper wins the game.
     */
    @Test
    void winByDefeatingTheCryptKeeper() {
        Game game = AsciiLevels.game("#@B#");
        Monster cryptKeeper = game.level().monsters().getFirst();

        cryptKeeper.takeDamage(cryptKeeper.health() - 1, game);
        game.moveHero(Direction.EAST);
        assertEquals(GameState.WON, game.state());
    }

    /**
     * Checks that a finished game ignores the player until it is restarted.
     */
    @Test
    void restartOnlyFinishedGames() {
        Game game = AsciiLevels.game("#@o.#");

        game.restart();
        assertEquals(GameState.PLAYING, game.state());
        restUntilTheEnd(game);
        game.moveHero(Direction.WEST);
        assertEquals(GameState.LOST, game.state());
        game.restart();
        assertEquals(GameState.PLAYING, game.state());
        assertEquals(game.hero().stats().maxHealth(), game.hero().health());
    }

    /**
     * Checks that the observers hear about every turn played.
     */
    @Test
    void notifyObserversAfterEveryTurn() {
        Game game = AsciiLevels.game("#@..#");
        AtomicInteger notifications = new AtomicInteger(0);

        game.addObserver(notifications::incrementAndGet);
        for (int i = 0; i < TURNS_PLAYED; i++) {
            game.rest();
        }
        assertEquals(TURNS_PLAYED, notifications.get());
    }

    /**
     * Lets turns go by until the game is over, or for a long while.
     */
    private static void restUntilTheEnd(Game game) {
        for (int i = 0; (i < MAXIMUM_TURNS) && game.isPlaying(); i++) {
            game.rest();
        }
    }
}
