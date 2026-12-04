/*
 * Miguel Lozano Pinilla
 * FieldOfViewTest.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.dungeon;

import com.miguellozano.heirloom.model.AsciiLevels;
import com.miguellozano.heirloom.model.geometry.Position;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of what the hero can see.
 */
class FieldOfViewTest {

    private static final int DEPTH = 1;

    /**
     * Checks that walls can be seen but hide whatever lies behind them.
     */
    @Test
    void hideWhatLiesBehindWalls() {
        Level level = AsciiLevels.level(DEPTH,
                "#########",
                "#@..#...#",
                "#########");
        Set<Position> visible = FieldOfView.visiblePositions(level.entrance(), level);

        assertTrue(visible.contains(new Position(3, 1)));
        assertTrue(visible.contains(new Position(4, 1)));
        assertFalse(visible.contains(new Position(5, 1)));
    }

    /**
     * Checks that nothing beyond the radius can be seen, even in the open.
     */
    @Test
    void limitSightToTheRadius() {
        Level level = AsciiLevels.level(DEPTH, "@" + ".".repeat(FieldOfView.RADIUS + 1));
        Set<Position> visible = FieldOfView.visiblePositions(level.entrance(), level);

        assertTrue(visible.contains(new Position(FieldOfView.RADIUS, 0)));
        assertFalse(visible.contains(new Position(FieldOfView.RADIUS + 1, 0)));
    }
}
