/*
 * Miguel Lozano Pinilla
 * TeleportScroll.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.item;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.creature.Hero;

/**
 * Scroll that takes the hero to a random free cell of the level: a handy way out of trouble.
 */
public final class TeleportScroll extends Consumable {

    /**
     * Creates a teleport scroll.
     */
    public TeleportScroll(ItemType type) {
        super(type);
    }

    /**
     * Moves the hero to a random free cell.
     */
    @Override
    public void use(Hero user, World world) {
        world.log("you read the scroll and vanish in a flash of light.");
        user.moveTo(world.randomFreePosition(), world);
    }
}
