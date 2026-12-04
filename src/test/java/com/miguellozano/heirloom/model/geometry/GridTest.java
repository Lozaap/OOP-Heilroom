/*
 * Miguel Lozano Pinilla
 * GridTest.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.geometry;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of the generic grid.
 */
class GridTest {

    private static final int WIDTH = 4;
    private static final int HEIGHT = 3;

    /**
     * Checks that every cell starts with the initial value and keeps what is stored in it.
     */
    @Test
    void storeValues() {
        Grid<String> grid = new Grid<>(WIDTH, HEIGHT, "rock");
        Position cell = new Position(2, 1);

        grid.set(cell, "gold");
        assertEquals("gold", grid.valueAt(cell));
        assertEquals("rock", grid.valueAt(Position.ORIGIN));
        assertEquals(WIDTH * HEIGHT, grid.positions().size());
    }

    /**
     * Checks which positions lie inside the grid.
     */
    @Test
    void knowItsBounds() {
        Grid<Integer> grid = new Grid<>(WIDTH, HEIGHT, 0);

        assertTrue(grid.contains(new Position(WIDTH - 1, HEIGHT - 1)));
        assertFalse(grid.contains(new Position(WIDTH, 0)));
        assertFalse(grid.contains(new Position(0, -1)));
    }

    /**
     * Checks that positions outside the grid are rejected instead of wrapping around.
     */
    @Test
    void rejectPositionsOutside() {
        Grid<Integer> grid = new Grid<>(WIDTH, HEIGHT, 0);

        assertThrows(IllegalArgumentException.class, () -> grid.valueAt(new Position(-1, 1)));
    }
}
