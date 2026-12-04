/*
 * Miguel Lozano Pinilla
 * WeightedTableTest.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.dungeon;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of the weighted random table.
 */
class WeightedTableTest {

    private static final long SEED = 3;
    private static final int DRAWS = 1000;
    private static final int MINIMUM_SHARE_PERCENT = 80;
    private static final int ONE_HUNDRED_PERCENT = 100;

    /**
     * Checks that candidates without weight are never drawn.
     */
    @Test
    void neverDrawWeightlessEntries() {
        Map<String, Integer> weights = Map.of("common", 1, "impossible", 0);
        WeightedTable<String> table = new WeightedTable<>(weights.keySet(), weights::get);
        Random random = new Random(SEED);

        for (int i = 0; i < DRAWS; i++) {
            assertEquals("common", table.randomEntry(random));
        }
    }

    /**
     * Checks that heavier entries come up more often, in proportion to their weight.
     */
    @Test
    void favorHeavierEntries() {
        Map<String, Integer> weights = Map.of("heavy", 9, "light", 1);
        WeightedTable<String> table = new WeightedTable<>(weights.keySet(), weights::get);
        Random random = new Random(SEED);
        long heavyDraws = IntStream.range(0, DRAWS)
                .mapToObj(i -> table.randomEntry(random))
                .filter("heavy"::equals)
                .count();

        assertTrue(heavyDraws * ONE_HUNDRED_PERCENT > (long) DRAWS * MINIMUM_SHARE_PERCENT);
    }

    /**
     * Checks that a table with nothing to draw says so instead of drawing.
     */
    @Test
    void refuseToDrawFromEmptyTables() {
        WeightedTable<String> table = new WeightedTable<>(List.of("impossible"), entry -> 0);

        assertTrue(table.isEmpty());
        assertThrows(IllegalStateException.class, () -> table.randomEntry(new Random(SEED)));
    }
}
