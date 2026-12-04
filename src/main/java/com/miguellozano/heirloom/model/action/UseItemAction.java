/*
 * Miguel Lozano Pinilla
 * UseItemAction.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.action;

import com.miguellozano.heirloom.model.World;
import com.miguellozano.heirloom.model.creature.Hero;

/**
 * The hero uses one of the items carried in the inventory.
 */
public final class UseItemAction implements Action {

    private final Hero user;
    private final int slot;

    /**
     * Creates the use of the item kept in an inventory slot, counting from zero.
     */
    public UseItemAction(Hero user, int slot) {
        this.user = user;
        this.slot = slot;
    }

    /**
     * Tells whether the slot holds an item that would have some effect right now.
     */
    @Override
    public boolean isPossible(World world) {
        return user.itemAt(slot).filter(item -> item.isUsableIn(world)).isPresent();
    }

    /**
     * Uses the item kept in the slot.
     */
    @Override
    public void perform(World world) {
        user.itemAt(slot).ifPresent(item -> user.use(item, world));
    }
}
