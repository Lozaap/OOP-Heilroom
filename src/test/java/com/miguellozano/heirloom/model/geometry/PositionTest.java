/*
 * Miguel Lozano Pinilla
 * PositionTest.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.geometry;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of positions on the grid.
 */
class PositionTest {

    private static final Position CENTER = new Position(5, 5);

    /**
     * Checks that each neighbor lies one step away in its direction.
     */
    @Test
    void findNeighbors() {
        assertEquals(new Position(5, 4), CENTER.neighbor(Direction.NORTH));
        assertEquals(new Position(5, 6), CENTER.neighbor(Direction.SOUTH));
        assertEquals(new Position(6, 5), CENTER.neighbor(Direction.EAST));
        assertEquals(new Position(4, 5), CENTER.neighbor(Direction.WEST));
    }

    /**
     * Checks that only orthogonal neighbors count as adjacent.
     */
    @Test
    void detectAdjacentPositions() {
        assertTrue(CENTER.isAdjacentTo(new Position(5, 6)));
        assertFalse(CENTER.isAdjacentTo(new Position(6, 6)));
        assertFalse(CENTER.isAdjacentTo(CENTER));
    }

    /**
     * Checks that rectangles list every cell, row by row.
     */
    @Test
    void listTheCellsOfRectangles() {
        List<Position> expected = List.of(
                new Position(1, 2), new Position(2, 2), new Position(3, 2),
                new Position(1, 3), new Position(2, 3), new Position(3, 3));

        assertEquals(expected, Position.rectangle(new Position(1, 2), 3, 2));
    }
}
