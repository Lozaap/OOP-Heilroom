/*
 * Miguel Lozano Pinilla
 * Stats.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.creature;

/**
 * Combat statistics of a creature, or the bonus that a piece of equipment grants.
 */
public record Stats(int maxHealth, int attack, int defense) {

    /**
     * Returns a bonus that only raises attack.
     */
    public static Stats attackBonus(int attack) {
        return new Stats(0, attack, 0);
    }

    /**
     * Returns a bonus that only raises defense.
     */
    public static Stats defenseBonus(int defense) {
        return new Stats(0, 0, defense);
    }

    /**
     * Returns the sum of these statistics and the given ones.
     */
    public Stats plus(Stats other) {
        return new Stats(maxHealth + other.maxHealth, attack + other.attack,
                defense + other.defense);
    }
}
