/*
 * Miguel Lozano Pinilla
 * LineTest.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.geometry;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of straight lines between cells.
 */
class LineTest {

    private static final int MAXIMUM_STEP = 1;

    /**
     * Checks that a line starts and ends at the given positions.
     */
    @Test
    void includeBothEnds() {
        Position start = new Position(1, 1);
        Position end = new Position(7, 4);
        List<Position> line = Line.positionsBetween(start, end);

        assertEquals(start, line.getFirst());
        assertEquals(end, line.getLast());
    }

    /**
     * Checks that consecutive cells of a line always touch, at least diagonally.
     */
    @Test
    void keepConsecutiveCellsTogether() {
        List<Position> line = Line.positionsBetween(new Position(0, 0), new Position(9, -4));

        for (int i = 1; i < line.size(); i++) {
            Position previous = line.get(i - 1);
            Position current = line.get(i);
            assertTrue(Math.abs(current.x() - previous.x()) <= MAXIMUM_STEP);
            assertTrue(Math.abs(current.y() - previous.y()) <= MAXIMUM_STEP);
        }
    }

    /**
     * Checks that a line from a position to itself is a single cell.
     */
    @Test
    void reduceEmptyLinesToOneCell() {
        Position position = new Position(3, 3);

        assertEquals(List.of(position), Line.positionsBetween(position, position));
    }
}
