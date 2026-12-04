/*
 * Miguel Lozano Pinilla
 * Rarity.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.dungeon;

/**
 * How often something appears in the dungeon: from which depth on, and how likely it is
 * compared with the rest (its weight).
 */
public record Rarity(int minimumDepth, int weight) {

    /** Rarity of the things that never appear at random. */
    public static final Rarity NEVER = new Rarity(0, 0);

    /**
     * Returns the weight at the given depth, which is zero above the minimum depth.
     */
    public int weightAt(int depth) {
        return (depth >= minimumDepth) ? weight : 0;
    }
}
