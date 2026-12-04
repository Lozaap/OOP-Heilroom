/*
 * Miguel Lozano Pinilla
 * Inventory.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.creature;

import com.miguellozano.heirloom.model.item.Consumable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * The consumables carried by the hero, kept in the order in which they were picked up.
 */
public final class Inventory {

    /** Maximum number of items that can be carried at once. */
    public static final int CAPACITY = 9;

    private final List<Consumable> items = new ArrayList<>();

    /**
     * Tells whether there is no room for more items.
     */
    public boolean isFull() {
        return items.size() >= CAPACITY;
    }

    /**
     * Adds an item. There must be room for it.
     */
    public void add(Consumable item) {
        if (isFull()) {
            throw new IllegalStateException("The inventory is full");
        }
        items.add(item);
    }

    /**
     * Removes an item.
     */
    public void remove(Consumable item) {
        items.remove(item);
    }

    /**
     * Returns the item in a slot, counting from zero, if there is one.
     */
    public Optional<Consumable> itemAt(int slot) {
        return ((slot >= 0) && (slot < items.size())) ? Optional.of(items.get(slot)) :
                Optional.empty();
    }

    /**
     * Returns the items carried, as a read-only list.
     */
    public List<Consumable> items() {
        return Collections.unmodifiableList(items);
    }
}
