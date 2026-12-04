/*
 * Miguel Lozano Pinilla
 * AsciiLevels.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model;

import com.miguellozano.heirloom.model.creature.Boss;
import com.miguellozano.heirloom.model.creature.Monster;
import com.miguellozano.heirloom.model.creature.MonsterType;
import com.miguellozano.heirloom.model.dungeon.Level;
import com.miguellozano.heirloom.model.dungeon.Tile;
import com.miguellozano.heirloom.model.geometry.Grid;
import com.miguellozano.heirloom.model.geometry.Position;
import com.miguellozano.heirloom.model.item.ItemType;

import java.util.Map;
import java.util.Random;
import java.util.function.Function;

/**
 * Builds small hand-made levels and games for the tests out of rows of symbols: '#' wall,
 * '.' floor, '>' stairs, '@' entrance, 'r' rat, 'o' orc, 'B' crypt keeper, '!' healing
 * potion, '?' lightning scroll, ')' dagger and '/' sword.
 */
public final class AsciiLevels {

    private static final long SEED = 42;
    private static final char WALL = '#';
    private static final char STAIRS = '>';
    private static final char ENTRANCE = '@';
    private static final Map<Character, Function<Position, Monster>> MONSTERS = Map.of(
            'r', position -> new Monster(MonsterType.RAT, position),
            'o', position -> new Monster(MonsterType.ORC, position),
            'B', Boss::new);
    private static final Map<Character, ItemType> ITEMS = Map.of(
            '!', ItemType.HEALING_POTION,
            '?', ItemType.LIGHTNING_SCROLL,
            ')', ItemType.DAGGER,
            '/', ItemType.SWORD);

    /**
     * Prevents instantiation: this class only offers static methods.
     */
    private AsciiLevels() {
    }

    /**
     * Returns a game in which every level is built from the given rows.
     */
    public static Game game(String... rows) {
        return new Game(new Random(SEED), depth -> level(depth, rows));
    }

    /**
     * Returns a level of the given depth built from the rows.
     */
    public static Level level(int depth, String... rows) {
        Grid<Tile> tiles = new Grid<>(rows[0].length(), rows.length, Tile.FLOOR);
        Position entrance = tiles.positions().stream()
                .filter(position -> symbolAt(rows, position) == ENTRANCE)
                .findFirst()
                .orElseThrow();

        for (Position position : tiles.positions()) {
            tiles.set(position, tileFor(symbolAt(rows, position)));
        }
        Level level = new Level(depth, tiles, entrance);
        populate(level, rows);
        return level;
    }

    /**
     * Adds the monsters and items drawn in the rows to the level.
     */
    private static void populate(Level level, String... rows) {
        for (Position position : level.positions()) {
            char symbol = symbolAt(rows, position);
            if (MONSTERS.containsKey(symbol)) {
                level.addMonster(MONSTERS.get(symbol).apply(position));
            }
            if (ITEMS.containsKey(symbol)) {
                level.placeItem(position, ITEMS.get(symbol).newItem());
            }
        }
    }

    /**
     * Returns the tile that lies under a symbol.
     */
    private static Tile tileFor(char symbol) {
        return switch (symbol) {
            case WALL -> Tile.WALL;
            case STAIRS -> Tile.STAIRS;
            default -> Tile.FLOOR;
        };
    }

    /**
     * Returns the symbol drawn at a position of the rows.
     */
    private static char symbolAt(String[] rows, Position position) {
        return rows[position.y()].charAt(position.x());
    }
}
