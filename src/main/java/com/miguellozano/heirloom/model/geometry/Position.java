/*
 * Miguel Lozano Pinilla
 * Position.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.geometry;

import java.util.ArrayList;
import java.util.List;

/**
 * Immutable coordinates of a cell: x grows towards the east and y towards the south.
 */
public record Position(int x, int y) {

    /** Top-left cell of any grid. */
    public static final Position ORIGIN = new Position(0, 0);

    private static final int ADJACENT_DISTANCE = 1;

    /**
     * Returns every position of a rectangle, row by row, given its top-left corner and size.
     */
    public static List<Position> rectangle(Position corner, int width, int height) {
        List<Position> positions = new ArrayList<>();

        for (int row = corner.y(); row < corner.y() + height; row++) {
            for (int column = corner.x(); column < corner.x() + width; column++) {
                positions.add(new Position(column, row));
            }
        }
        return positions;
    }

    /**
     * Returns the position one step away in the given direction.
     */
    public Position neighbor(Direction direction) {
        return new Position(x + direction.horizontalStep(), y + direction.verticalStep());
    }

    /**
     * Returns the number of orthogonal steps needed to reach the other position.
     */
    public int distanceTo(Position other) {
        return Math.abs(x - other.x) + Math.abs(y - other.y);
    }

    /**
     * Returns the straight-line distance to the other position.
     */
    public double straightDistanceTo(Position other) {
        return Math.hypot(x - other.x, y - other.y);
    }

    /**
     * Tells whether the other position is exactly one orthogonal step away.
     */
    public boolean isAdjacentTo(Position other) {
        return distanceTo(other) == ADJACENT_DISTANCE;
    }
}
