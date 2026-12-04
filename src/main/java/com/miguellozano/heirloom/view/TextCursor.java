/*
 * Miguel Lozano Pinilla
 * TextCursor.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Rectangle;

/**
 * Writes lines of text and bars one below the other, like a typewriter, keeping track of where
 * the next one goes.
 */
final class TextCursor {

    private static final int BAR_HEIGHT = 6;
    private static final int SPACE_AFTER_BAR = 6;
    private static final int PARAGRAPH_SPACE = 12;

    private final Graphics2D canvas;
    private final int left;
    private final int width;
    private int top;

    /**
     * Creates a cursor that writes inside a column of the canvas, starting from the top.
     */
    TextCursor(Graphics2D canvas, int left, int top, int width) {
        this.canvas = canvas;
        this.left = left;
        this.top = top;
        this.width = width;
    }

    /**
     * Changes the font of the lines that follow.
     */
    void useFont(Font font) {
        canvas.setFont(font);
    }

    /**
     * Writes a line of text in the given color and moves to the next line.
     */
    void write(String text, Color color) {
        FontMetrics metrics = canvas.getFontMetrics();

        canvas.setColor(color);
        canvas.drawString(text, left, top + metrics.getAscent());
        top += metrics.getHeight();
    }

    /**
     * Draws a bar as wide as the column and moves below it.
     */
    void drawBar(ProgressBar bar, int value, int maximum) {
        bar.draw(canvas, new Rectangle(left, top, width, BAR_HEIGHT), value, maximum);
        top += BAR_HEIGHT + SPACE_AFTER_BAR;
    }

    /**
     * Leaves some blank space before the next paragraph.
     */
    void skipParagraph() {
        top += PARAGRAPH_SPACE;
    }
}
