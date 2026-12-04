/*
 * Miguel Lozano Pinilla
 * FieldOfView.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.dungeon;

import com.miguellozano.heirloom.model.geometry.Line;
import com.miguellozano.heirloom.model.geometry.Position;

import java.util.Set;
import java.util.stream.Collectors;

/**
 * Works out which cells can be seen from a position: those within a radius whose line of
 * sight is not blocked. Blocking cells can be seen themselves, which is why walls get drawn.
 */
public final class FieldOfView {

    /** How far, in cells, the hero can see. */
    public static final int RADIUS = 8;

    /**
     * Prevents instantiation: this class only offers static methods.
     */
    private FieldOfView() {
    }

    /**
     * Returns the positions of the level that can be seen from the origin.
     */
    public static Set<Position> visiblePositions(Position origin, Level level) {
        return level.positions().stream()
                .filter(target -> isWithinRadius(origin, target))
                .filter(target -> isInLineOfSight(origin, target, level))
                .collect(Collectors.toSet());
    }

    /**
     * Tells whether the target is close enough to the origin to be seen.
     */
    private static boolean isWithinRadius(Position origin, Position target) {
        return origin.straightDistanceTo(target) <= RADIUS;
    }

    /**
     * Tells whether every cell between the origin and the target lets sight through.
     */
    private static boolean isInLineOfSight(Position origin, Position target, Level level) {
        return Line.positionsBetween(origin, target).stream()
                .filter(position -> !position.equals(origin) && !position.equals(target))
                .allMatch(level::isTransparent);
    }
}
