/*
 * Miguel Lozano Pinilla
 * LightningScroll.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.item;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.creature.Hero;
import com.miguellozano.heirloom.model.creature.Monster;

/**
 * Scroll that strikes the nearest visible monster with a lightning bolt, whatever its defense.
 */
public final class LightningScroll extends Consumable {

    private static final int DAMAGE = 15;

    /**
     * Creates a lightning scroll.
     */
    public LightningScroll(ItemType type) {
        super(type);
    }

    /**
     * Tells whether there is a monster in sight to strike.
     */
    @Override
    public boolean isUsableIn(World world) {
        return world.nearestVisibleMonster().isPresent();
    }

    /**
     * Strikes the nearest visible monster.
     */
    @Override
    public void use(Hero user, World world) {
        world.nearestVisibleMonster().ifPresent(target -> strike(target, world));
    }

    /**
     * Deals the damage of the bolt to the target.
     */
    private static void strike(Monster target, World world) {
        world.log("a lightning bolt strikes " + target.name() + " for " + DAMAGE + " damage!");
        target.takeDamage(DAMAGE, world);
    }
}
