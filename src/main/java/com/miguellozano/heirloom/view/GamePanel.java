/*
 * Miguel Lozano Pinilla
 * GamePanel.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.view;

import com.miguellozano.heirloom.model.Game;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * Panel that shows part of the game. It prepares the canvas and leaves the drawing itself to
 * its subclasses.
 */
@SuppressWarnings("serial")
abstract class GamePanel extends JPanel {

    private final Game game;

    /**
     * Creates a panel that shows the given game over a background color.
     */
    GamePanel(Game game, Color background) {
        this.game = game;
        setBackground(background);
    }

    /**
     * Returns the game shown by the panel.
     */
    protected Game game() {
        return game;
    }

    /**
     * Clears the panel, smooths its text and lets the subclass draw its contents.
     */
    @Override
    protected final void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D canvas = (Graphics2D) graphics;

        canvas.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        drawContents(canvas);
    }

    /**
     * Draws the contents of the panel on a canvas that is already prepared.
     */
    protected abstract void drawContents(Graphics2D canvas);
}
