/*
 * Miguel Lozano Pinilla
 * HealingPotion.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.item;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.creature.Hero;

/**
 * Potion that restores part of the hero's health.
 */
public final class HealingPotion extends Consumable {

    private static final int HEALING = 12;

    /**
     * Creates a healing potion.
     */
    public HealingPotion(ItemType type) {
        super(type);
    }

    /**
     * Tells whether the hero is hurt, since drinking it in full health would waste it.
     */
    @Override
    public boolean isUsableIn(World world) {
        Hero hero = world.hero();
        return hero.health() < hero.stats().maxHealth();
    }

    /**
     * Heals the hero.
     */
    @Override
    public void use(Hero user, World world) {
        user.heal(HEALING);
        world.log("you drink the healing potion and feel much better.");
    }
}
