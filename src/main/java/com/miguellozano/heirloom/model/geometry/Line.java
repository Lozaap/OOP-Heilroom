/*
 * Miguel Lozano Pinilla
 * Line.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.geometry;

import java.util.ArrayList;
import java.util.List;

/**
 * Straight lines between cells, used to check lines of sight and to dig corridors.
 */
public final class Line {

    /**
     * Prevents instantiation: this class only offers static methods.
     */
    private Line() {
    }

    /**
     * Returns the cells crossed by a straight line between two positions, ordered from start
     * to end and with both ends included.
     */
    public static List<Position> positionsBetween(Position start, Position end) {
        int horizontalDistance = end.x() - start.x();
        int verticalDistance = end.y() - start.y();
        int steps = Math.max(Math.abs(horizontalDistance), Math.abs(verticalDistance));
        List<Position> positions = new ArrayList<>(List.of(start));

        for (int i = 1; i <= steps; i++) {
            double progress = (double) i / steps;
            positions.add(new Position(
                    start.x() + (int) Math.round(horizontalDistance * progress),
                    start.y() + (int) Math.round(verticalDistance * progress)));
        }
        return positions;
    }
}
