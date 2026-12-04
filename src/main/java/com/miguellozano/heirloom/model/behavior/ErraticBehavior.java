/*
 * Miguel Lozano Pinilla
 * ErraticBehavior.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.behavior;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.action.Action;
import com.miguellozano.heirloom.model.creature.Monster;

/**
 * Decorator that makes any behavior unpredictable: some turns, chosen at random, the monster
 * moves aimlessly instead of doing what the wrapped behavior decides.
 */
public final class ErraticBehavior implements Behavior {

    private static final int ONE_HUNDRED_PERCENT = 100;

    private final Behavior wrapped;
    private final int randomMovePercent;
    private final Behavior randomWalk = new WanderBehavior();

    /**
     * Wraps a behavior so that random moves replace it the given percent of the turns.
     */
    public ErraticBehavior(Behavior wrapped, int randomMovePercent) {
        this.wrapped = wrapped;
        this.randomMovePercent = randomMovePercent;
    }

    /**
     * Returns a random move or, the rest of the turns, the action of the wrapped behavior.
     */
    @Override
    public Action nextAction(Monster monster, World world) {
        if (world.random().nextInt(ONE_HUNDRED_PERCENT) < randomMovePercent) {
            return randomWalk.nextAction(monster, world);
        }
        return wrapped.nextAction(monster, world);
    }
}
