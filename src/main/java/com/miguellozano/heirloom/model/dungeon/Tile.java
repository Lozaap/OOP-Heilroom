/*
 * Miguel Lozano Pinilla
 * Tile.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.dungeon;

/**
 * Kinds of cell that levels are made of.
 */
public enum Tile {

    WALL(false),
    FLOOR(true),
    STAIRS(true);

    private final boolean isOpen;

    /**
     * Creates a kind of tile that is either open space or solid rock.
     */
    Tile(boolean isOpen) {
        this.isOpen = isOpen;
    }

    /**
     * Tells whether creatures can walk on this tile.
     */
    public boolean isWalkable() {
        return isOpen;
    }

    /**
     * Tells whether sight can go through this tile.
     */
    public boolean isTransparent() {
        return isOpen;
    }
}
