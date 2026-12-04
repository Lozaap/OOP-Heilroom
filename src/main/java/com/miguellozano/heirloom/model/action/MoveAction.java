/*
 * Miguel Lozano Pinilla
 * MoveAction.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.action;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.creature.Creature;
import com.miguellozano.heirloom.model.geometry.Direction;
import com.miguellozano.heirloom.model.geometry.Position;

/**
 * A creature takes one step in a direction.
 */
public final class MoveAction implements Action {

    private final Creature mover;
    private final Direction direction;

    /**
     * Creates the move of a creature in a direction.
     */
    public MoveAction(Creature mover, Direction direction) {
        this.mover = mover;
        this.direction = direction;
    }

    /**
     * Tells whether the destination is walkable and nobody stands on it.
     */
    @Override
    public boolean isPossible(World world) {
        return world.isFree(destination());
    }

    /**
     * Moves the creature to the destination.
     */
    @Override
    public void perform(World world) {
        mover.moveTo(destination(), world);
    }

    /**
     * Returns the cell where the creature would end up.
     */
    private Position destination() {
        return mover.position().neighbor(direction);
    }
}
