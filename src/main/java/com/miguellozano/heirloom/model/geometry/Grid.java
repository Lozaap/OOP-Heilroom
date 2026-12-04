/*
 * Miguel Lozano Pinilla
 * Grid.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.geometry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Rectangular grid that stores a value of any type in each of its cells.
 *
 * @param <T> type of the values stored in the cells
 */
public final class Grid<T> {

    private final int width;
    private final int height;
    private final List<T> cells;

    /**
     * Creates a grid of the given size in which every cell holds the initial value.
     */
    public Grid(int width, int height, T initialValue) {
        this.width = width;
        this.height = height;
        this.cells = new ArrayList<>(Collections.nCopies(width * height, initialValue));
    }

    /**
     * Returns the number of columns.
     */
    public int width() {
        return width;
    }

    /**
     * Returns the number of rows.
     */
    public int height() {
        return height;
    }

    /**
     * Tells whether the position lies inside the grid.
     */
    public boolean contains(Position position) {
        return (position.x() >= 0) && (position.x() < width) &&
                (position.y() >= 0) && (position.y() < height);
    }

    /**
     * Returns the value stored at a position inside the grid.
     */
    public T valueAt(Position position) {
        return cells.get(indexOf(position));
    }

    /**
     * Stores a value at a position inside the grid.
     */
    public void set(Position position, T value) {
        cells.set(indexOf(position), value);
    }

    /**
     * Returns every position of the grid, row by row.
     */
    public List<Position> positions() {
        return Position.rectangle(Position.ORIGIN, width, height);
    }

    /**
     * Returns the index of the cell that stores a position, which must lie inside the grid.
     */
    private int indexOf(Position position) {
        if (!contains(position)) {
            throw new IllegalArgumentException("Position outside the grid: " + position);
        }
        return position.y() * width + position.x();
    }
}
