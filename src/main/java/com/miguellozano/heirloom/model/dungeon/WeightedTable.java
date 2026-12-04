/*
 * Miguel Lozano Pinilla
 * WeightedTable.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.dungeon;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import java.util.function.ToIntFunction;

/**
 * Set of entries that can be drawn at random, each one with a probability proportional to its
 * weight.
 *
 * @param <T> type of the entries
 */
public final class WeightedTable<T> {

    private final List<T> entries = new ArrayList<>();
    private final List<Integer> weights = new ArrayList<>();
    private int totalWeight = 0;

    /**
     * Creates a table with the given candidates, weighted by the given function. Candidates
     * without a positive weight are left out.
     */
    public WeightedTable(Collection<T> candidates, ToIntFunction<T> weightOf) {
        for (T candidate : candidates) {
            add(candidate, weightOf.applyAsInt(candidate));
        }
    }

    /**
     * Tells whether the table has no entries to draw.
     */
    public boolean isEmpty() {
        return entries.isEmpty();
    }

    /**
     * Returns a random entry, more likely the heavier it is. The table must not be empty.
     */
    public T randomEntry(Random random) {
        if (isEmpty()) {
            throw new IllegalStateException("There are no entries to draw");
        }
        int ticket = random.nextInt(totalWeight);
        int i = 0;

        while (ticket >= weights.get(i)) {
            ticket -= weights.get(i);
            i++;
        }
        return entries.get(i);
    }

    /**
     * Adds an entry with its weight, unless the weight is not positive.
     */
    private void add(T entry, int weight) {
        if (weight > 0) {
            entries.add(entry);
            weights.add(weight);
            totalWeight += weight;
        }
    }
}
