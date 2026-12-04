/*
 * Miguel Lozano Pinilla
 * Sprite.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.view;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Map;

/**
 * Small pixel-art image described with text. Every character of a row is a pixel: a letter
 * picks a color of the palette below and a dot leaves the pixel transparent. Each pixel of the
 * art becomes a square of {@link #SCALE} by {@link #SCALE} pixels on screen.
 */
final class Sprite {

    /** Width and height of the art, in pixels. */
    static final int PIXELS = 8;
    /** Number of screen pixels that each pixel of the art takes in each direction. */
    static final int SCALE = 3;
    /** Width and height of a sprite on screen, which is also the size of a map cell. */
    static final int SIZE = PIXELS * SCALE;

    private static final char TRANSPARENT = '.';
    private static final Map<Character, Color> COLORS = Map.ofEntries(
            Map.entry('k', new Color(0x1B1426)),    // outline
            Map.entry('w', new Color(0xF4F0E6)),    // white
            Map.entry('l', new Color(0xB9B4C7)),    // light grey, steel
            Map.entry('g', new Color(0x7E788C)),    // grey
            Map.entry('d', new Color(0x4C4659)),    // dark grey
            Map.entry('s', new Color(0xF0C39C)),    // skin
            Map.entry('h', new Color(0x7A4A2A)),    // hair
            Map.entry('n', new Color(0x9A6332)),    // leather
            Map.entry('N', new Color(0x5E3B1E)),    // dark leather, wood
            Map.entry('b', new Color(0x4A82DB)),    // blue
            Map.entry('B', new Color(0x2C4E92)),    // dark blue
            Map.entry('r', new Color(0xDB4450)),    // red
            Map.entry('p', new Color(0xEE9AAE)),    // pink
            Map.entry('y', new Color(0xF6D74A)),    // yellow
            Map.entry('o', new Color(0xE29A33)),    // gold
            Map.entry('e', new Color(0x67B14E)),    // green
            Map.entry('E', new Color(0x3C6E2F)),    // dark green
            Map.entry('v', new Color(0x9466D1)),    // violet
            Map.entry('V', new Color(0x56368D)),    // dark violet
            Map.entry('c', new Color(0x8FE0EE)),    // cyan
            Map.entry('C', new Color(0x3F8EA8)),    // teal
            Map.entry('i', new Color(0xEDE4C8)),    // bone
            Map.entry('a', new Color(0xE4CF99)),    // parchment
            Map.entry('A', new Color(0xB89C5E)),    // parchment edge
            Map.entry('f', new Color(0x2A2238)),    // floor
            Map.entry('F', new Color(0x352C47)),    // floor speck
            Map.entry('m', new Color(0x4D4166)),    // stone
            Map.entry('M', new Color(0x32293F)),    // mortar
            Map.entry('L', new Color(0x66598A)),    // lit stone
            Map.entry('q', new Color(0x0F0B16)));   // pit

    private final BufferedImage image = new BufferedImage(SIZE, SIZE, BufferedImage.TYPE_INT_ARGB);

    /**
     * Creates a sprite from its rows of color codes, from top to bottom.
     */
    Sprite(String... rows) {
        Graphics2D canvas = image.createGraphics();

        for (int y = 0; y < rows.length; y++) {
            for (int x = 0; x < rows[y].length(); x++) {
                paintPixel(canvas, rows[y].charAt(x), x, y);
            }
        }
        canvas.dispose();
    }

    /**
     * Draws the sprite with its top-left corner at the given point of the screen.
     */
    void draw(Graphics2D canvas, int left, int top) {
        canvas.drawImage(image, left, top, null);
    }

    /**
     * Paints a pixel of the art as a square of the color of its code.
     */
    private static void paintPixel(Graphics2D canvas, char code, int x, int y) {
        if (code != TRANSPARENT) {
            canvas.setColor(colorOf(code));
            canvas.fillRect(x * SCALE, y * SCALE, SCALE, SCALE);
        }
    }

    /**
     * Returns the color of a code, which must belong to the palette.
     */
    private static Color colorOf(char code) {
        Color color = COLORS.get(code);

        if (color == null) {
            throw new IllegalArgumentException("Unknown color code: " + code);
        }
        return color;
    }
}
