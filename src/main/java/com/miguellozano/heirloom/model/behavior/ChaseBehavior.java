/*
 * Miguel Lozano Pinilla
 * ChaseBehavior.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.behavior;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.action.Action;
import com.miguellozano.heirloom.model.action.AttackAction;
import com.miguellozano.heirloom.model.action.MoveAction;
import com.miguellozano.heirloom.model.action.WaitAction;
import com.miguellozano.heirloom.model.creature.Hero;
import com.miguellozano.heirloom.model.creature.Monster;
import com.miguellozano.heirloom.model.geometry.Direction;
import com.miguellozano.heirloom.model.geometry.Position;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Attacks the hero when it is next to the monster, walks towards it while in sight and waits
 * otherwise. Sight is mutual: the monster sees the hero whenever the hero sees the monster.
 */
public final class ChaseBehavior implements Behavior {

    /**
     * Returns an attack, a step towards the hero or a wait, in that order of preference.
     */
    @Override
    public Action nextAction(Monster monster, World world) {
        Hero hero = world.hero();

        if (monster.position().isAdjacentTo(hero.position())) {
            return new AttackAction(monster, hero);
        }
        if (world.isVisible(monster.position())) {
            return stepTowards(monster, hero.position(), world);
        }
        return new WaitAction();
    }

    /**
     * Returns the first possible move that brings the monster closer to the target, or a wait
     * if every such move is blocked.
     */
    private static Action stepTowards(Monster monster, Position target, World world) {
        return approachingDirections(monster.position(), target).stream()
                .<Action>map(direction -> new MoveAction(monster, direction))
                .filter(move -> move.isPossible(world))
                .findFirst()
                .orElseGet(WaitAction::new);
    }

    /**
     * Returns the directions that bring the origin closer to the target, the one that best
     * follows the straight line towards it first.
     */
    private static List<Direction> approachingDirections(Position origin, Position target) {
        int currentDistance = origin.distanceTo(target);

        return Arrays.stream(Direction.values())
                .filter(direction -> origin.neighbor(direction).distanceTo(target) <
                        currentDistance)
                .sorted(Comparator.comparingDouble(
                        direction -> origin.neighbor(direction).straightDistanceTo(target)))
                .toList();
    }
}
