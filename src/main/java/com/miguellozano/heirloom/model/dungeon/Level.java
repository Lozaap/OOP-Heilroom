/*
 * Miguel Lozano Pinilla
 * Level.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.model.dungeon;

import com.miguellozano.heirloom.model.creature.Monster;
import com.miguellozano.heirloom.model.geometry.Grid;
import com.miguellozano.heirloom.model.geometry.Position;
import com.miguellozano.heirloom.model.item.Item;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * One floor of the dungeon: its map, the monsters that live in it, the items lying around and
 * the cells that the hero has already explored.
 */
public final class Level {

    private final int depth;
    private final Grid<Tile> tiles;
    private final Grid<Boolean> explored;
    private final Position entrance;
    private final List<Monster> monsters = new ArrayList<>();
    private final Map<Position, Item> items = new HashMap<>();

    /**
     * Creates an unexplored level, still empty of monsters and items.
     */
    public Level(int depth, Grid<Tile> tiles, Position entrance) {
        this.depth = depth;
        this.tiles = tiles;
        this.explored = new Grid<>(tiles.width(), tiles.height(), false);
        this.entrance = entrance;
    }

    /**
     * Returns how deep the level lies, starting at 1.
     */
    public int depth() {
        return depth;
    }

    /**
     * Returns the number of columns of the map.
     */
    public int width() {
        return tiles.width();
    }

    /**
     * Returns the number of rows of the map.
     */
    public int height() {
        return tiles.height();
    }

    /**
     * Returns the position where the hero arrives.
     */
    public Position entrance() {
        return entrance;
    }

    /**
     * Returns every position of the map, row by row.
     */
    public List<Position> positions() {
        return tiles.positions();
    }

    /**
     * Returns the tile at a position. Everything outside the map counts as wall.
     */
    public Tile tileAt(Position position) {
        return tiles.contains(position) ? tiles.valueAt(position) : Tile.WALL;
    }

    /**
     * Tells whether creatures can walk on a position.
     */
    public boolean isWalkable(Position position) {
        return tileAt(position).isWalkable();
    }

    /**
     * Tells whether sight can go through a position.
     */
    public boolean isTransparent(Position position) {
        return tileAt(position).isTransparent();
    }

    /**
     * Tells whether there are stairs leading down at a position.
     */
    public boolean hasStairsAt(Position position) {
        return tileAt(position) == Tile.STAIRS;
    }

    /**
     * Tells whether a position is plain floor with neither a monster nor an item on it.
     */
    public boolean isEmptyFloor(Position position) {
        return (tileAt(position) == Tile.FLOOR) && monsterAt(position).isEmpty() &&
                itemAt(position).isEmpty();
    }

    /**
     * Turns the floor at a position into stairs leading down.
     */
    public void placeStairs(Position position) {
        tiles.set(position, Tile.STAIRS);
    }

    /**
     * Tells whether the hero has ever seen a position.
     */
    public boolean isExplored(Position position) {
        return explored.contains(position) && explored.valueAt(position);
    }

    /**
     * Remembers the given positions, which must lie inside the map, as explored.
     */
    public void markExplored(Collection<Position> positions) {
        for (Position position : positions) {
            explored.set(position, true);
        }
    }

    /**
     * Returns the monsters that are still alive, as a read-only list.
     */
    public List<Monster> monsters() {
        return Collections.unmodifiableList(monsters);
    }

    /**
     * Returns the monster standing at a position, if any.
     */
    public Optional<Monster> monsterAt(Position position) {
        return monsters.stream()
                .filter(monster -> monster.position().equals(position))
                .findFirst();
    }

    /**
     * Adds a monster to the level.
     */
    public void addMonster(Monster monster) {
        monsters.add(monster);
    }

    /**
     * Removes a monster from the level.
     */
    public void removeMonster(Monster monster) {
        monsters.remove(monster);
    }

    /**
     * Returns the item lying at a position, if any.
     */
    public Optional<Item> itemAt(Position position) {
        return Optional.ofNullable(items.get(position));
    }

    /**
     * Leaves an item lying at a position.
     */
    public void placeItem(Position position, Item item) {
        items.put(position, item);
    }

    /**
     * Removes the item lying at a position.
     */
    public void removeItemAt(Position position) {
        items.remove(position);
    }
}
