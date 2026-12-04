/*
 * Miguel Lozano Pinilla
 * Room.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.dungeon;

import com.miguellozano.heirloom.model.geometry.Position;

import java.util.List;

/**
 * Rectangular room of a level, described by its top-left corner and its size.
 */
public record Room(int x, int y, int width, int height) {

    private static final int WALL_THICKNESS = 1;

    /**
     * Returns the cell at the center of the room.
     */
    public Position center() {
        return new Position(x + width / 2, y + height / 2);
    }

    /**
     * Tells whether both rooms overlap or lie so close that no wall would separate them.
     */
    public boolean overlaps(Room other) {
        return (x - WALL_THICKNESS < other.x + other.width) &&
                (other.x - WALL_THICKNESS < x + width) &&
                (y - WALL_THICKNESS < other.y + other.height) &&
                (other.y - WALL_THICKNESS < y + height);
    }

    /**
     * Returns every cell inside the room.
     */
    public List<Position> positions() {
        return Position.rectangle(new Position(x, y), width, height);
    }
}
