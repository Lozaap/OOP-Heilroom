/*
 * Miguel Lozano Pinilla
 * MapPanel.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.view;

import com.miguellozano.heirloom.model.Game;
import com.miguellozano.heirloom.model.creature.Monster;
import com.miguellozano.heirloom.model.dungeon.Level;
import com.miguellozano.heirloom.model.geometry.Position;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;

/**
 * Draws the part of the level that the hero has explored. Remembered cells that are out of
 * sight appear darkened, and only the cells in sight show their items and monsters.
 */
@SuppressWarnings("serial")
final class MapPanel extends GamePanel {

    private static final int HEALTH_BAR_HEIGHT = 3;
    private static final int HINT_GAP = 36;
    private static final Font HEADLINE_FONT = new Font(Font.MONOSPACED, Font.BOLD, 30);
    private static final Font HINT_FONT = new Font(Font.MONOSPACED, Font.PLAIN, 15);

    /**
     * Creates the panel, sized to fit the levels of the game.
     */
    MapPanel(Game game) {
        super(game, Palette.BACKGROUND);
        setPreferredSize(new Dimension(game.level().width() * Sprite.SIZE,
                game.level().height() * Sprite.SIZE));
    }

    /**
     * Paints the map with its contents and, once the game is over, the closing screen.
     */
    @Override
    protected void drawContents(Graphics2D canvas) {
        drawTiles(canvas);
        drawItems(canvas);
        drawMonsters(canvas);
        draw(canvas, Sprites.HERO, game().hero().position());
        drawEndScreen(canvas);
    }

    /**
     * Draws every explored tile, covering with fog those out of sight.
     */
    private void drawTiles(Graphics2D canvas) {
        Level level = game().level();

        for (Position position : level.positions()) {
            if (level.isExplored(position)) {
                draw(canvas, Sprites.tile(level.tileAt(position)), position);
                coverIfHidden(canvas, position);
            }
        }
    }

    /**
     * Covers a cell with fog when the hero cannot see it right now.
     */
    private void coverIfHidden(Graphics2D canvas, Position position) {
        if (!game().isVisible(position)) {
            canvas.setColor(Palette.FOG);
            canvas.fill(cellArea(position));
        }
    }

    /**
     * Draws the items lying in sight.
     */
    private void drawItems(Graphics2D canvas) {
        Level level = game().level();

        for (Position position : level.positions()) {
            if (game().isVisible(position)) {
                level.itemAt(position).ifPresent(
                        item -> draw(canvas, Sprites.item(item.type()), position));
            }
        }
    }

    /**
     * Draws the monsters in sight, with a health bar under those that are hurt.
     */
    private void drawMonsters(Graphics2D canvas) {
        for (Monster monster : game().level().monsters()) {
            if (game().isVisible(monster.position())) {
                draw(canvas, Sprites.monster(monster.type()), monster.position());
                drawHealthBarIfHurt(canvas, monster);
            }
        }
    }

    /**
     * Draws a health bar along the bottom of the cell of a monster, if it is hurt.
     */
    private void drawHealthBarIfHurt(Graphics2D canvas, Monster monster) {
        int maxHealth = monster.stats().maxHealth();
        Rectangle cell = cellArea(monster.position());

        if (monster.health() < maxHealth) {
            Rectangle bar = new Rectangle(cell.x, cell.y + cell.height - HEALTH_BAR_HEIGHT,
                    cell.width, HEALTH_BAR_HEIGHT);
            ProgressBar.HEALTH.draw(canvas, bar, monster.health(), maxHealth);
        }
    }

    /**
     * Darkens the map and announces the outcome once the game is over.
     */
    private void drawEndScreen(Graphics2D canvas) {
        if (!game().isPlaying()) {
            int middle = getHeight() / 2;

            canvas.setColor(Palette.OVERLAY);
            canvas.fillRect(0, 0, getWidth(), getHeight());
            canvas.setFont(HEADLINE_FONT);
            canvas.setColor(Palette.GOLD);
            drawCentered(canvas, headline(), middle);
            canvas.setFont(HINT_FONT);
            canvas.setColor(Palette.TEXT);
            drawCentered(canvas, "Press R to play again", middle + HINT_GAP);
        }
    }

    /**
     * Returns the headline that sums up how the game has ended.
     */
    private String headline() {
        return switch (game().state()) {
            case WON -> "THE HEIRLOOM IS YOURS";
            case LOST -> "YOU HAVE FALLEN";
            case PLAYING -> "";
        };
    }

    /**
     * Writes a line of text horizontally centered on the given baseline.
     */
    private void drawCentered(Graphics2D canvas, String text, int baseline) {
        int textWidth = canvas.getFontMetrics().stringWidth(text);
        canvas.drawString(text, (getWidth() - textWidth) / 2, baseline);
    }

    /**
     * Draws a sprite on the cell of a position.
     */
    private static void draw(Graphics2D canvas, Sprite sprite, Position position) {
        Rectangle cell = cellArea(position);
        sprite.draw(canvas, cell.x, cell.y);
    }

    /**
     * Returns the area of the screen that the cell of a position takes.
     */
    private static Rectangle cellArea(Position position) {
        return new Rectangle(position.x() * Sprite.SIZE, position.y() * Sprite.SIZE,
                Sprite.SIZE, Sprite.SIZE);
    }
}
