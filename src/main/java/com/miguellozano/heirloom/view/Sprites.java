/*
 * Miguel Lozano Pinilla
 * Sprites.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.view;

import com.miguellozano.heirloom.model.creature.MonsterType;
import com.miguellozano.heirloom.model.dungeon.Tile;
import com.miguellozano.heirloom.model.item.ItemType;

/**
 * Pixel art of the game, drawn in code so that the game needs no image files. The switches
 * below have no default branch on purpose: adding a tile, monster or item that has no sprite
 * yet is a compilation error.
 */
final class Sprites {

    /** The hero, sword in hand. */
    static final Sprite HERO = new Sprite(
            "..hhhh..",
            ".hhhhhh.",
            ".hksskhl",
            "..ssss.l",
            ".bbbbbbl",
            "s.bbbb.s",
            "..bBBb..",
            "..N..N..");

    private static final Sprite FLOOR = new Sprite(
            "ffffffff",
            "ffffffff",
            "ffffFfff",
            "ffffffff",
            "fFffffff",
            "ffffffff",
            "ffffffFf",
            "ffffffff");

    private static final Sprite WALL = new Sprite(
            "LLLLLLLM",
            "mmmmmmmM",
            "mmmmmmmM",
            "MMMMMMMM",
            "LLLMLLLL",
            "mmmMmmmm",
            "mmmMmmmm",
            "MMMMMMMM");

    private static final Sprite STAIRS = new Sprite(
            "qqqqqqqq",
            "qqqqqqoq",
            "qqqqqoLq",
            "qqqqoLmq",
            "qqqoLmmq",
            "qqoLmmmq",
            "qoLmmmmq",
            "qqqqqqqq");

    private static final Sprite RAT = new Sprite(
            "........",
            "........",
            "...gg...",
            "..gggg.p",
            ".gggggp.",
            "kgggggg.",
            "pgggggg.",
            "..p..p..");

    private static final Sprite BAT = new Sprite(
            "........",
            "V......V",
            "VV.vv.VV",
            "VVvvvvVV",
            ".Vvrvrv.",
            "..vvvv..",
            "...vv...",
            "........");

    private static final Sprite SKELETON = new Sprite(
            "..iiii..",
            ".iiiiii.",
            ".ikiiki.",
            "..iiii..",
            "...ii...",
            ".iiiiii.",
            "...ii...",
            "..i..i..");

    private static final Sprite ORC = new Sprite(
            "........",
            "..EEEE..",
            ".eeeeee.",
            ".ereere.",
            ".eweewe.",
            "..eeee..",
            ".nnnnnn.",
            ".e.nn.e.");

    private static final Sprite WRAITH = new Sprite(
            "..cccc..",
            ".cccccc.",
            ".ckcckc.",
            ".cccccc.",
            ".cccccc.",
            "cccccccc",
            "cCcCcCcC",
            "c.c..c.c");

    private static final Sprite CRYPT_KEEPER = new Sprite(
            "o.o.o.o.",
            "ooooooo.",
            ".VVVVV..",
            ".VrVrV..",
            ".VVVVV..",
            "VVvvvVVV",
            "VvvvvvV.",
            "VVVVVVV.");

    private static final Sprite HEALING_POTION = new Sprite(
            "...NN...",
            "...ll...",
            "..lrrl..",
            ".lrrrrl.",
            ".lrwrrl.",
            ".lrrrrl.",
            "..llll..",
            "........");

    private static final Sprite LIGHTNING_SCROLL = new Sprite(
            ".AaaaaA.",
            ".aaaayy.",
            ".aaayya.",
            ".aayyya.",
            ".ayyyaa.",
            ".aayyaa.",
            ".ayyaaa.",
            ".AaaaaA.");

    private static final Sprite TELEPORT_SCROLL = new Sprite(
            ".AaaaaA.",
            ".avvvva.",
            ".vaaaav.",
            ".vavvav.",
            ".vavaav.",
            ".vaavva.",
            ".avaaaa.",
            ".AaaaaA.");

    private static final Sprite DAGGER = new Sprite(
            "........",
            "......l.",
            ".....l..",
            "....l...",
            "...l....",
            "..o.....",
            ".N......",
            "........");

    private static final Sprite SWORD = new Sprite(
            ".......w",
            "......l.",
            ".....l..",
            "....l...",
            ".o.l....",
            "..o.....",
            ".N.o....",
            "N.......");

    private static final Sprite WAR_AXE = new Sprite(
            "....ll..",
            "...llll.",
            "...lNll.",
            "....N...",
            "...N....",
            "..N.....",
            ".N......",
            "........");

    private static final Sprite LEATHER_ARMOR = new Sprite(
            "........",
            "nnn..nnn",
            "nnnnnnnn",
            ".nnnnnn.",
            ".nnnnnn.",
            ".NNoNNN.",
            ".nnnnnn.",
            "........");

    private static final Sprite CHAIN_MAIL = new Sprite(
            "........",
            "ggg..ggg",
            "glglglgl",
            ".lglglg.",
            ".glglgl.",
            ".ddoddd.",
            ".lglglg.",
            "........");

    /**
     * Prevents instantiation: this class only holds sprites.
     */
    private Sprites() {
    }

    /**
     * Returns the sprite of a kind of tile.
     */
    static Sprite tile(Tile tile) {
        return switch (tile) {
            case WALL -> Sprites.WALL;
            case FLOOR -> Sprites.FLOOR;
            case STAIRS -> Sprites.STAIRS;
        };
    }

    /**
     * Returns the sprite of a type of monster.
     */
    static Sprite monster(MonsterType type) {
        return switch (type) {
            case RAT -> Sprites.RAT;
            case BAT -> Sprites.BAT;
            case SKELETON -> Sprites.SKELETON;
            case ORC -> Sprites.ORC;
            case WRAITH -> Sprites.WRAITH;
            case CRYPT_KEEPER -> Sprites.CRYPT_KEEPER;
        };
    }

    /**
     * Returns the sprite of a type of item.
     */
    static Sprite item(ItemType type) {
        return switch (type) {
            case HEALING_POTION -> Sprites.HEALING_POTION;
            case LIGHTNING_SCROLL -> Sprites.LIGHTNING_SCROLL;
            case TELEPORT_SCROLL -> Sprites.TELEPORT_SCROLL;
            case DAGGER -> Sprites.DAGGER;
            case SWORD -> Sprites.SWORD;
            case WAR_AXE -> Sprites.WAR_AXE;
            case LEATHER_ARMOR -> Sprites.LEATHER_ARMOR;
            case CHAIN_MAIL -> Sprites.CHAIN_MAIL;
        };
    }
}
