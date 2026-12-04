/*
 * Miguel Lozano Pinilla
 * LevelGeneratorTest.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.dungeon;

import com.miguellozano.heirloom.model.creature.MonsterType;
import com.miguellozano.heirloom.model.geometry.Direction;
import com.miguellozano.heirloom.model.geometry.Position;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of the random level generator, repeated over many seeds.
 */
class LevelGeneratorTest {

    private static final int SEEDS = 30;
    private static final long SEED = 7;
    private static final int FIRST_DEPTH = 1;
    private static final int SAFE_DISTANCE = 1;

    /**
     * Checks that every walkable cell can be reached on foot from the entrance.
     */
    @Test
    void connectEveryRoom() {
        for (int seed = 0; seed < SEEDS; seed++) {
            Level level = new LevelGenerator(new Random(seed)).newLevel(FIRST_DEPTH);
            long walkableCells = level.positions().stream().filter(level::isWalkable).count();

            assertEquals(walkableCells, reachableCells(level).size());
        }
    }

    /**
     * Checks that every level but the last one has stairs leading down.
     */
    @Test
    void placeStairsOnEveryLevelButTheLast() {
        LevelGenerator generator = new LevelGenerator(new Random(SEED));

        for (int depth = FIRST_DEPTH; depth < LevelGenerator.FINAL_DEPTH; depth++) {
            Level level = generator.newLevel(depth);
            assertTrue(level.positions().stream().anyMatch(level::hasStairsAt));
        }
    }

    /**
     * Checks that the last level has no stairs and is guarded by the crypt keeper.
     */
    @Test
    void guardTheLastLevelWithTheCryptKeeper() {
        Level level = new LevelGenerator(new Random(SEED)).newLevel(LevelGenerator.FINAL_DEPTH);

        assertFalse(level.positions().stream().anyMatch(level::hasStairsAt));
        assertTrue(level.monsters().stream()
                .anyMatch(monster -> monster.type() == MonsterType.CRYPT_KEEPER));
    }

    /**
     * Checks that no monster waits right next to the entrance.
     */
    @Test
    void keepTheEntranceSafe() {
        for (int seed = 0; seed < SEEDS; seed++) {
            Level level = new LevelGenerator(new Random(seed)).newLevel(FIRST_DEPTH);
            Position entrance = level.entrance();

            assertTrue(level.monsters().stream()
                    .allMatch(monster -> monster.position().distanceTo(entrance) > SAFE_DISTANCE));
        }
    }

    /**
     * Checks that the same seed always builds the same level.
     */
    @Test
    void buildTheSameLevelFromTheSameSeed() {
        Level first = new LevelGenerator(new Random(SEED)).newLevel(FIRST_DEPTH);
        Level second = new LevelGenerator(new Random(SEED)).newLevel(FIRST_DEPTH);

        for (Position position : first.positions()) {
            assertEquals(first.tileAt(position), second.tileAt(position));
        }
    }

    /**
     * Returns the cells that can be reached on foot from the entrance of a level.
     */
    private static Set<Position> reachableCells(Level level) {
        Set<Position> reached = new HashSet<>(List.of(level.entrance()));
        Deque<Position> pending = new ArrayDeque<>(reached);

        while (!pending.isEmpty()) {
            Position current = pending.pop();
            for (Direction direction : Direction.values()) {
                Position next = current.neighbor(direction);
                if (level.isWalkable(next) && reached.add(next)) {
                    pending.push(next);
                }
            }
        }
        return reached;
    }
}
