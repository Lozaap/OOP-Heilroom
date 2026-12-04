/*
 * Miguel Lozano Pinilla
 * ProgressBar.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.view;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

/**
 * Horizontal bar that shows how close a value is to its maximum.
 */
final class ProgressBar {

    /** Bar for health points. */
    static final ProgressBar HEALTH = new ProgressBar(Palette.HEALTH, Palette.HEALTH_MISSING);
    /** Bar for experience points. */
    static final ProgressBar EXPERIENCE =
            new ProgressBar(Palette.EXPERIENCE, Palette.EXPERIENCE_MISSING);

    private final Color filledColor;
    private final Color emptyColor;

    /**
     * Creates a bar with a color for the filled part and another one for the rest.
     */
    private ProgressBar(Color filledColor, Color emptyColor) {
        this.filledColor = filledColor;
        this.emptyColor = emptyColor;
    }

    /**
     * Draws the bar over an area, filled in proportion to the value.
     */
    void draw(Graphics2D canvas, Rectangle area, int value, int maximum) {
        int filledWidth = area.width * Math.min(value, maximum) / maximum;

        canvas.setColor(emptyColor);
        canvas.fill(area);
        canvas.setColor(filledColor);
        canvas.fillRect(area.x, area.y, filledWidth, area.height);
    }
}
