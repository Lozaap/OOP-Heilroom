/*
 * Miguel Lozano Pinilla
 * SidePanel.java
 * 03/12/2026 - v1.0
*/
package com.miguellozano.heirloom.view;

import com.miguellozano.heirloom.model.Game;
import com.miguellozano.heirloom.model.Names;
import com.miguellozano.heirloom.model.creature.Hero;
import com.miguellozano.heirloom.model.creature.Inventory;
import com.miguellozano.heirloom.model.creature.Stats;
import com.miguellozano.heirloom.model.dungeon.LevelGenerator;
import com.miguellozano.heirloom.model.item.Consumable;
import com.miguellozano.heirloom.model.item.EquipmentSlot;
import com.miguellozano.heirloom.model.item.Item;

import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.List;

/**
 * Shows the state of the hero (health, experience, statistics, equipment and inventory) and
 * reminds the player of the controls.
 */
@SuppressWarnings("serial")
final class SidePanel extends GamePanel {

    private static final int WIDTH = 248;
    private static final int MARGIN = 16;
    private static final int SEPARATOR_WIDTH = 1;
    private static final int CONTROLS_HEIGHT = 112;
    private static final String ROW_FORMAT = "%-9s%s";
    private static final String NOTHING = "-";
    private static final Font TITLE_FONT = new Font(Font.MONOSPACED, Font.BOLD, 24);
    private static final Font HEADING_FONT = new Font(Font.MONOSPACED, Font.BOLD, 13);
    private static final Font BODY_FONT = new Font(Font.MONOSPACED, Font.PLAIN, 13);
    private static final List<String> CONTROLS = List.of(
            row("move", "arrows / WASD"),
            row("attack", "walk into it"),
            row("use", "1 - 9"),
            row("wait", "space"),
            row("descend", "enter"));

    /**
     * Creates the panel for the given game.
     */
    SidePanel(Game game) {
        super(game, Palette.PANEL);
        setPreferredSize(new Dimension(WIDTH, 0));
        setBorder(BorderFactory.createMatteBorder(0, SEPARATOR_WIDTH, 0, 0, Palette.SEPARATOR));
    }

    /**
     * Writes the state of the hero at the top and the controls at the bottom.
     */
    @Override
    protected void drawContents(Graphics2D canvas) {
        int columnWidth = getWidth() - 2 * MARGIN;
        TextCursor cursor = new TextCursor(canvas, MARGIN, MARGIN, columnWidth);

        writeTitle(cursor);
        writeVitals(cursor, game().hero());
        writeEquipment(cursor, game().hero());
        writeInventory(cursor, game().hero().items());
        writeControls(new TextCursor(canvas, MARGIN, getHeight() - CONTROLS_HEIGHT, columnWidth));
    }

    /**
     * Writes the name of the game and the current depth.
     */
    private void writeTitle(TextCursor cursor) {
        cursor.useFont(TITLE_FONT);
        cursor.write("HEIRLOOM", Palette.GOLD);
        cursor.useFont(BODY_FONT);
        cursor.write("Depth " + game().level().depth() + " of " + LevelGenerator.FINAL_DEPTH,
                Palette.TEXT_DIM);
        cursor.skipParagraph();
    }

    /**
     * Writes the health, experience and combat statistics of the hero.
     */
    private static void writeVitals(TextCursor cursor, Hero hero) {
        Stats stats = hero.stats();

        cursor.write(row("Health", hero.health() + " / " + stats.maxHealth()), Palette.TEXT);
        cursor.drawBar(ProgressBar.HEALTH, hero.health(), stats.maxHealth());
        cursor.write(row("Level " + hero.level(),
                "XP " + hero.experience() + " / " + hero.experienceToNextLevel()), Palette.TEXT);
        cursor.drawBar(ProgressBar.EXPERIENCE, hero.experience(), hero.experienceToNextLevel());
        cursor.write(row("Attack", String.valueOf(stats.attack())), Palette.TEXT);
        cursor.write(row("Defense", String.valueOf(stats.defense())), Palette.TEXT);
        cursor.skipParagraph();
    }

    /**
     * Writes the piece of equipment worn in each slot.
     */
    private static void writeEquipment(TextCursor cursor, Hero hero) {
        writeHeading(cursor, "EQUIPMENT");
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            String piece = hero.equipmentIn(slot).map(Item::name).orElse(NOTHING);
            cursor.write(row(Names.displayName(slot), piece), Palette.TEXT);
        }
        cursor.skipParagraph();
    }

    /**
     * Writes the items carried, numbered by their key. Items that would have no effect right
     * now appear faded.
     */
    private void writeInventory(TextCursor cursor, List<Consumable> items) {
        writeHeading(cursor, "INVENTORY " + items.size() + "/" + Inventory.CAPACITY);
        if (items.isEmpty()) {
            cursor.write(NOTHING, Palette.TEXT_FAINT);
        }
        for (int i = 0; i < items.size(); i++) {
            Consumable item = items.get(i);
            Color color = item.isUsableIn(game()) ? Palette.TEXT : Palette.TEXT_DIM;
            cursor.write((i + 1) + "  " + item.name(), color);
        }
    }

    /**
     * Writes the list of controls.
     */
    private static void writeControls(TextCursor cursor) {
        writeHeading(cursor, "CONTROLS");
        for (String control : CONTROLS) {
            cursor.write(control, Palette.TEXT_DIM);
        }
    }

    /**
     * Writes the heading of a section and leaves the body font ready for its lines.
     */
    private static void writeHeading(TextCursor cursor, String heading) {
        cursor.useFont(HEADING_FONT);
        cursor.write(heading, Palette.GOLD);
        cursor.useFont(BODY_FONT);
    }

    /**
     * Returns a line made of a label and a value, aligned in two columns.
     */
    private static String row(String label, String value) {
        return String.format(ROW_FORMAT, label, value);
    }
}
