/*
 * Miguel Lozano Pinilla
 * MonsterType.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.creature;

import com.miguellozano.heirloom.model.Names;
import com.miguellozano.heirloom.model.behavior.Behavior;
import com.miguellozano.heirloom.model.behavior.ChaseBehavior;
import com.miguellozano.heirloom.model.behavior.ErraticBehavior;
import com.miguellozano.heirloom.model.dungeon.Rarity;

/**
 * Catalogue of monsters: how strong they are, how much experience they are worth, where they
 * appear and how they behave.
 */
public enum MonsterType {

    // Columns: stats (max health, attack, defense), experience reward,
    // rarity (minimum depth, weight) and behavior.
    RAT(new Stats(6, 3, 0), 3, new Rarity(1, 40), new ChaseBehavior()),
    BAT(new Stats(4, 4, 0), 2, new Rarity(1, 30), erraticChase(50)),
    SKELETON(new Stats(12, 5, 2), 6, new Rarity(2, 30), new ChaseBehavior()),
    ORC(new Stats(20, 7, 3), 10, new Rarity(3, 25), new ChaseBehavior()),
    WRAITH(new Stats(16, 9, 2), 12, new Rarity(4, 20), erraticChase(25)),
    CRYPT_KEEPER(new Stats(60, 12, 4), 0, Rarity.NEVER, new ChaseBehavior());

    private final Stats stats;
    private final int experience;
    private final Rarity rarity;
    private final Behavior behavior;

    /**
     * Creates a type of monster with its statistics, reward, rarity and behavior.
     */
    MonsterType(Stats stats, int experience, Rarity rarity, Behavior behavior) {
        this.stats = stats;
        this.experience = experience;
        this.rarity = rarity;
        this.behavior = behavior;
    }

    /**
     * Returns the statistics of every monster of this type.
     */
    public Stats stats() {
        return stats;
    }

    /**
     * Returns the experience that the hero gains by killing one of these monsters.
     */
    public int experience() {
        return experience;
    }

    /**
     * Returns how often these monsters appear and from which depth on.
     */
    public Rarity rarity() {
        return rarity;
    }

    /**
     * Returns the behavior shared by every monster of this type. Behaviors keep no state, so
     * a single instance is enough.
     */
    public Behavior behavior() {
        return behavior;
    }

    /**
     * Returns the name used in messages, such as "crypt keeper".
     */
    public String displayName() {
        return Names.displayName(this);
    }

    /**
     * Returns a chase that gets replaced by a random move the given percent of the turns.
     */
    private static Behavior erraticChase(int randomMovePercent) {
        return new ErraticBehavior(new ChaseBehavior(), randomMovePercent);
    }
}
