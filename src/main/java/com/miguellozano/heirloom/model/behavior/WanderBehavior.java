/*
 * Miguel Lozano Pinilla
 * WanderBehavior.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.behavior;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.action.Action;
import com.miguellozano.heirloom.model.action.MoveAction;
import com.miguellozano.heirloom.model.action.WaitAction;
import com.miguellozano.heirloom.model.creature.Monster;
import com.miguellozano.heirloom.model.geometry.Direction;

/**
 * Moves in a random direction, or waits when that way is blocked.
 */
public final class WanderBehavior implements Behavior {

    /**
     * Returns a move in a random direction, or a wait if that move is not possible.
     */
    @Override
    public Action nextAction(Monster monster, World world) {
        Direction[] directions = Direction.values();
        Direction direction = directions[world.random().nextInt(directions.length)];
        Action move = new MoveAction(monster, direction);

        return move.isPossible(world) ? move : new WaitAction();
    }
}
