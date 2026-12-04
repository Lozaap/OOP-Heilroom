/*
 * Miguel Lozano Pinilla
 * LevelGenerator.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.dungeon;

import com.miguellozano.heirloom.model.creature.Boss;
import com.miguellozano.heirloom.model.creature.Monster;
import com.miguellozano.heirloom.model.creature.MonsterType;
import com.miguellozano.heirloom.model.geometry.Grid;
import com.miguellozano.heirloom.model.geometry.Line;
import com.miguellozano.heirloom.model.geometry.Position;
import com.miguellozano.heirloom.model.item.ItemType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Random;
import java.util.function.Function;

/**
 * Builds random levels made of rectangular rooms joined by corridors, and fills them with
 * monsters and items suited to their depth.
 */
public final class LevelGenerator {

    /** Depth of the last level, where the crypt keeper guards the heirloom. */
    public static final int FINAL_DEPTH = 5;

    private static final int MAP_WIDTH = 36;
    private static final int MAP_HEIGHT = 22;
    private static final int BORDER = 1;
    private static final int ROOM_ATTEMPTS = 60;
    private static final int MINIMUM_ROOMS = 5;
    private static final int MINIMUM_ROOM_SIZE = 4;
    private static final int MAXIMUM_ROOM_WIDTH = 9;
    private static final int MAXIMUM_ROOM_HEIGHT = 6;
    private static final int MAXIMUM_MONSTERS_PER_ROOM = 2;
    private static final int MAXIMUM_ITEMS_PER_ROOM = 1;

    private final Random random;

    /**
     * Creates a generator that takes all its decisions from the given random source.
     */
    public LevelGenerator(Random random) {
        this.random = random;
    }

    /**
     * Returns a new level for the given depth. The hero enters through the center of the first
     * room, and the center of the room farthest from it holds the goal: stairs leading down on
     * every level but the last one, where the crypt keeper waits instead.
     */
    public Level newLevel(int depth) {
        List<Room> rooms = roomLayout();
        Position entrance = rooms.getFirst().center();
        Level level = new Level(depth, carvedTiles(rooms), entrance);

        placeGoal(level, farthestCenter(rooms, entrance));
        populate(level, rooms.subList(1, rooms.size()));
        return level;
    }

    /**
     * Returns enough non-overlapping rooms, in the order in which corridors will join them.
     */
    private List<Room> roomLayout() {
        List<Room> rooms = randomRooms();

        while (rooms.size() < MINIMUM_ROOMS) {
            rooms = randomRooms();
        }
        return rooms;
    }

    /**
     * Returns the rooms that fit without overlapping after many random attempts.
     */
    private List<Room> randomRooms() {
        List<Room> rooms = new ArrayList<>();

        for (int i = 0; i < ROOM_ATTEMPTS; i++) {
            Room candidate = randomRoom();
            if (rooms.stream().noneMatch(candidate::overlaps)) {
                rooms.add(candidate);
            }
        }
        return rooms;
    }

    /**
     * Returns a room of random size and position that leaves the border of the map untouched.
     */
    private Room randomRoom() {
        int width = randomBetween(MINIMUM_ROOM_SIZE, MAXIMUM_ROOM_WIDTH);
        int height = randomBetween(MINIMUM_ROOM_SIZE, MAXIMUM_ROOM_HEIGHT);
        int x = randomBetween(BORDER, MAP_WIDTH - BORDER - width);
        int y = randomBetween(BORDER, MAP_HEIGHT - BORDER - height);

        return new Room(x, y, width, height);
    }

    /**
     * Returns a random number between both limits, both included.
     */
    private int randomBetween(int minimum, int maximum) {
        return random.nextInt(minimum, maximum + 1);
    }

    /**
     * Returns a map of solid rock with the rooms dug out and joined in order by corridors.
     */
    private Grid<Tile> carvedTiles(List<Room> rooms) {
        Grid<Tile> tiles = new Grid<>(MAP_WIDTH, MAP_HEIGHT, Tile.WALL);

        for (Room room : rooms) {
            dig(tiles, room.positions());
        }
        for (int i = 1; i < rooms.size(); i++) {
            digCorridor(tiles, rooms.get(i - 1).center(), rooms.get(i).center());
        }
        return tiles;
    }

    /**
     * Digs an L-shaped corridor between two positions, turning at a random corner.
     */
    private void digCorridor(Grid<Tile> tiles, Position start, Position end) {
        Position corner = random.nextBoolean() ? new Position(end.x(), start.y()) :
                new Position(start.x(), end.y());

        dig(tiles, Line.positionsBetween(start, corner));
        dig(tiles, Line.positionsBetween(corner, end));
    }

    /**
     * Turns the given positions into floor.
     */
    private static void dig(Grid<Tile> tiles, List<Position> positions) {
        for (Position position : positions) {
            tiles.set(position, Tile.FLOOR);
        }
    }

    /**
     * Returns the room center that lies farthest from the given position.
     */
    private static Position farthestCenter(List<Room> rooms, Position origin) {
        return rooms.stream()
                .map(Room::center)
                .max(Comparator.comparingInt(center -> center.distanceTo(origin)))
                .orElse(origin);
    }

    /**
     * Places the goal of the level: the crypt keeper on the last level and stairs on the rest.
     */
    private static void placeGoal(Level level, Position goal) {
        if (level.depth() == FINAL_DEPTH) {
            level.addMonster(new Boss(goal));
        } else {
            level.placeStairs(goal);
        }
    }

    /**
     * Scatters monsters and items, drawn from tables suited to the depth, across the rooms.
     */
    private void populate(Level level, List<Room> rooms) {
        WeightedTable<MonsterType> monsters =
                spawnTable(MonsterType.class, MonsterType::rarity, level.depth());
        WeightedTable<ItemType> items = spawnTable(ItemType.class, ItemType::rarity, level.depth());

        for (Room room : rooms) {
            for (Position cell : emptyCells(level, room, MAXIMUM_MONSTERS_PER_ROOM)) {
                level.addMonster(new Monster(monsters.randomEntry(random), cell));
            }
            for (Position cell : emptyCells(level, room, MAXIMUM_ITEMS_PER_ROOM)) {
                level.placeItem(cell, items.randomEntry(random).newItem());
            }
        }
    }

    /**
     * Returns a random number, up to the maximum, of random empty floor cells of the room.
     */
    private List<Position> emptyCells(Level level, Room room, int maximum) {
        List<Position> cells = new ArrayList<>(room.positions());

        cells.removeIf(cell -> !level.isEmptyFloor(cell));
        Collections.shuffle(cells, random);
        return cells.subList(0, Math.min(cells.size(), randomBetween(0, maximum)));
    }

    /**
     * Returns a table with every constant of an enum, weighted by its rarity at the given depth.
     */
    private static <E extends Enum<E>> WeightedTable<E> spawnTable(
            Class<E> type, Function<E, Rarity> rarityOf, int depth) {
        return new WeightedTable<>(EnumSet.allOf(type),
                constant -> rarityOf.apply(constant).weightAt(depth));
    }
}
