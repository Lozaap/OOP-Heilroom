/*
 * Miguel Lozano Pinilla
 * World.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model;

import com.miguellozano.heirloom.model.creature.Hero;
import com.miguellozano.heirloom.model.creature.Monster;
import com.miguellozano.heirloom.model.geometry.Position;
import com.miguellozano.heirloom.model.item.Item;

import java.util.Optional;
import java.util.Random;

/**
 * The part of a game that creatures, actions and items may see and change while it is played.
 * Keeping it small keeps them unaware of how the rest of the game is organized.
 */
public interface World {

    /**
     * Returns the hero.
     */
    Hero hero();

    /**
     * Returns the source of every random decision, so that games can be replayed.
     */
    Random random();

    /**
     * Tells whether a creature could step on a position: it is walkable and nobody is there.
     */
    boolean isFree(Position position);

    /**
     * Tells whether the hero can see a position right now.
     */
    boolean isVisible(Position position);

    /**
     * Returns the item lying at a position, if any.
     */
    Optional<Item> itemAt(Position position);

    /**
     * Returns the visible monster closest to the hero, if any.
     */
    Optional<Monster> nearestVisibleMonster();

    /**
     * Returns a random free position of the current level.
     */
    Position randomFreePosition();

    /**
     * Removes the item lying at a position.
     */
    void removeItemAt(Position position);

    /**
     * Removes a monster from the current level.
     */
    void removeMonster(Monster monster);

    /**
     * Tells the player about something that has happened.
     */
    void log(String message);

    /**
     * Ends the game with the hero's victory.
     */
    void declareVictory();

    /**
     * Ends the game with the hero's defeat.
     */
    void declareDefeat();
}
