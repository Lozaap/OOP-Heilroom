/*
 * Miguel Lozano Pinilla
 * LogPanel.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.view;

import com.miguellozano.heirloom.model.Game;

import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.List;

/**
 * Shows the latest messages of the game, the older ones fading away.
 */
@SuppressWarnings("serial")
final class LogPanel extends GamePanel {

    private static final int MARGIN = 10;
    private static final int LINE_HEIGHT = 18;
    private static final int SEPARATOR_HEIGHT = 1;
    private static final Font FONT = new Font(Font.MONOSPACED, Font.PLAIN, 13);
    private static final List<Color> COLORS_BY_AGE = List.of(
            Palette.TEXT, Palette.TEXT, Palette.TEXT_DIM, Palette.TEXT_DIM, Palette.TEXT_FAINT);

    /**
     * Creates the panel for the given game, tall enough for the visible messages.
     */
    LogPanel(Game game) {
        super(game, Palette.PANEL);
        setPreferredSize(new Dimension(0, COLORS_BY_AGE.size() * LINE_HEIGHT + 2 * MARGIN));
        setBorder(BorderFactory.createMatteBorder(SEPARATOR_HEIGHT, 0, 0, 0, Palette.SEPARATOR));
    }

    /**
     * Writes the latest messages, the newest at the bottom.
     */
    @Override
    protected void drawContents(Graphics2D canvas) {
        List<String> messages = game().latestMessages(COLORS_BY_AGE.size());
        TextCursor cursor = new TextCursor(canvas, MARGIN, MARGIN, getWidth() - 2 * MARGIN);

        cursor.useFont(FONT);
        for (int i = 0; i < messages.size(); i++) {
            int age = messages.size() - 1 - i;
            cursor.write(messages.get(i), COLORS_BY_AGE.get(age));
        }
    }
}
