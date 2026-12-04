/*
 * Miguel Lozano Pinilla
 * Item.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.item;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.creature.Hero;

/**
 * Object lying somewhere in the dungeon. Each kind of item decides what happens when the hero
 * steps on it.
 */
public abstract class Item {

    private final ItemType type;

    /**
     * Creates an item of the given type.
     */
    protected Item(ItemType type) {
        this.type = type;
    }

    /**
     * Returns the type of the item.
     */
    public ItemType type() {
        return type;
    }

    /**
     * Returns the name used in messages, such as "healing potion".
     */
    public String name() {
        return type.displayName();
    }

    /**
     * Lets the hero, who stands on the item, take it if he wants it.
     */
    public abstract void offerTo(Hero hero, World world);
}
