/*
 * Miguel Lozano Pinilla
 * Direction.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.geometry;

/**
 * The four directions in which creatures can move across the grid.
 */
public enum Direction {

    NORTH(0, -1),
    SOUTH(0, 1),
    EAST(1, 0),
    WEST(-1, 0);

    private final int horizontalStep;
    private final int verticalStep;

    /**
     * Creates a direction from the change in x and y produced by one step.
     */
    Direction(int horizontalStep, int verticalStep) {
        this.horizontalStep = horizontalStep;
        this.verticalStep = verticalStep;
    }

    /**
     * Returns how much x changes with one step in this direction.
     */
    public int horizontalStep() {
        return horizontalStep;
    }

    /**
     * Returns how much y changes with one step in this direction.
     */
    public int verticalStep() {
        return verticalStep;
    }
}
