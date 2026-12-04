/*
 * Miguel Lozano Pinilla
 * Consumable.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.item;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.creature.Hero;

/**
 * Item that the hero keeps in the inventory until using it up, such as a potion or a scroll.
 * Each subclass decides what using it does.
 */
public abstract class Consumable extends Item {

    /**
     * Creates a consumable of the given type.
     */
    protected Consumable(ItemType type) {
        super(type);
    }

    /**
     * Puts the item in the hero's inventory, as long as there is room for it.
     */
    @Override
    public void offerTo(Hero hero, World world) {
        if (hero.canCarryMore()) {
            hero.store(this);
            world.removeItemAt(hero.position());
            world.log("you pick up the " + name() + ".");
        } else {
            world.log("your pack is full, so you leave the " + name() + " behind.");
        }
    }

    /**
     * Tells whether using the item right now would have any effect. By default, it would.
     */
    public boolean isUsableIn(World world) {
        return true;
    }

    /**
     * Applies the effect of the item. The hero has already taken it out of the inventory.
     */
    public abstract void use(Hero user, World world);
}
