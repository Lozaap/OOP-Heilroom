/*
 * Miguel Lozano Pinilla
 * AttackAction.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.action;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.creature.Creature;

/**
 * Melee attack between two creatures standing next to each other. The damage is the attack
 * of the attacker minus the defense of the target, but never less than one point.
 */
public final class AttackAction implements Action {

    private static final int MINIMUM_DAMAGE = 1;

    private final Creature attacker;
    private final Creature target;

    /**
     * Creates the attack of one creature against another.
     */
    public AttackAction(Creature attacker, Creature target) {
        this.attacker = attacker;
        this.target = target;
    }

    /**
     * Tells whether both creatures are alive and next to each other.
     */
    @Override
    public boolean isPossible(World world) {
        return attacker.isAlive() && target.isAlive() &&
                attacker.position().isAdjacentTo(target.position());
    }

    /**
     * Hits the target and reports the damage dealt.
     */
    @Override
    public void perform(World world) {
        int damage = Math.max(MINIMUM_DAMAGE, attacker.stats().attack() - target.stats().defense());

        world.log(attacker.name() + " hit " + target.name() + " for " + damage + " damage.");
        target.takeDamage(damage, world);
    }
}
