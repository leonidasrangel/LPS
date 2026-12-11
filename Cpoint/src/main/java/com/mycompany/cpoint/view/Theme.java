package com.mycompany.cpoint.view;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.Window;
import java.util.HashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

/**
 * Look of the whole application.
 *
 * It installs FlatLaf with a minimalist palette (neutral grays and a single accent
 * color) and rounded borders, and offers small helpers that each screen calls to
 * style its card, title and main button. Colors live only here: the forms keep
 * the default colors so that the theme can be changed in one place.
 */
public final class Theme {

    public static final Color BACKGROUND = new Color(0xF3, 0xF4, 0xF6);
    public static final Color SURFACE = new Color(0xFF, 0xFF, 0xFF);
    public static final Color SURFACE_SOFT = new Color(0xF9, 0xFA, 0xFB);
    public static final Color BORDER = new Color(0xE5, 0xE7, 0xEB);
    public static final Color BORDER_STRONG = new Color(0xD1, 0xD5, 0xDB);
    public static final Color TEXT = new Color(0x11, 0x18, 0x27);
    public static final Color MUTED = new Color(0x6B, 0x72, 0x80);
    public static final Color ACCENT = new Color(0x2D, 0x5B, 0xD7);
    public static final Color ACCENT_HOVER = new Color(0x24, 0x4C, 0xB8);
    public static final Color ACCENT_PRESSED = new Color(0x1E, 0x3F, 0x9A);
    public static final Color SELECTION = new Color(0xE8, 0xEE, 0xFC);

    private static final int ARC = 10;
    private static final int CARD_ARC = 16;

    private Theme() {
    }

    /** Must run once, before the first screen is created. */
    public static void install() {
        Map<String, String> variables = new HashMap<>();
        variables.put("@accentColor", hex(ACCENT));
        variables.put("@background", hex(BACKGROUND));
        variables.put("@foreground", hex(TEXT));
        variables.put("@componentMargin", "4,8,4,8");
        FlatLaf.setGlobalExtraDefaults(variables);
        FlatLightLaf.setup();

        // A little more room inside buttons
        UIManager.put("Button.margin", new Insets(4, 14, 4, 14));

        // Rounded corners
        UIManager.put("Button.arc", ARC);
        UIManager.put("Component.arc", ARC);
        UIManager.put("TextComponent.arc", ARC);
        UIManager.put("CheckBox.arc", 6);
        UIManager.put("ScrollPane.arc", ARC);

        // Thin and quiet borders
        UIManager.put("Component.focusWidth", 1);
        UIManager.put("Component.innerFocusWidth", 0);
        UIManager.put("Button.innerFocusWidth", 0);
        UIManager.put("Component.borderColor", BORDER_STRONG);
        UIManager.put("Component.disabledBorderColor", BORDER);
        UIManager.put("Button.borderColor", BORDER_STRONG);
        UIManager.put("Button.disabledBorderColor", BORDER);

        // White surfaces; the gray stays around the cards
        UIManager.put("Panel.background", SURFACE);
        UIManager.put("OptionPane.background", SURFACE);
        UIManager.put("Button.background", SURFACE);
        UIManager.put("TextField.background", SURFACE);
        UIManager.put("PasswordField.background", SURFACE);
        UIManager.put("TextArea.background", SURFACE);
        UIManager.put("ComboBox.background", SURFACE);
        UIManager.put("Label.disabledForeground", MUTED);

        // Tables: taller rows, horizontal lines only
        UIManager.put("Table.rowHeight", 30);
        UIManager.put("Table.showHorizontalLines", Boolean.TRUE);
        UIManager.put("Table.showVerticalLines", Boolean.FALSE);
        UIManager.put("Table.intercellSpacing", new Dimension(0, 1));
        UIManager.put("Table.cellMargins", new Insets(2, 10, 2, 10));
        UIManager.put("Table.gridColor", BORDER);
        UIManager.put("Table.background", SURFACE);
        UIManager.put("Table.selectionBackground", SELECTION);
        UIManager.put("Table.selectionForeground", TEXT);
        UIManager.put("Table.selectionInactiveBackground", SELECTION);
        UIManager.put("Table.selectionInactiveForeground", TEXT);
        UIManager.put("TableHeader.height", 34);
        UIManager.put("TableHeader.cellMargins", new Insets(2, 10, 2, 10));
        UIManager.put("TableHeader.background", SURFACE_SOFT);
        UIManager.put("TableHeader.foreground", MUTED);
        UIManager.put("TableHeader.separatorColor", SURFACE_SOFT);
        UIManager.put("TableHeader.bottomSeparatorColor", BORDER);

        // The default button (activated by Enter) looks like the main action
        UIManager.put("Button.default.background", ACCENT);
        UIManager.put("Button.default.foreground", SURFACE);
        UIManager.put("Button.default.borderColor", ACCENT);
        UIManager.put("Button.default.focusedBackground", ACCENT);
        UIManager.put("Button.default.focusedBorderColor", ACCENT_PRESSED);
        UIManager.put("Button.default.hoverBackground", ACCENT_HOVER);
        UIManager.put("Button.default.pressedBackground", ACCENT_PRESSED);
        UIManager.put("Button.default.boldText", Boolean.TRUE);

        // Slim scroll bars
        UIManager.put("ScrollBar.width", 10);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ScrollBar.thumbInsets", new Insets(2, 2, 2, 2));
        UIManager.put("ScrollBar.track", SURFACE);

        UIManager.put("TitlePane.unifiedBackground", Boolean.TRUE);
    }

    /** White card with a rounded border; the window around it turns light gray. */
    public static void card(JPanel card) {
        card.putClientProperty(FlatClientProperties.STYLE,
                "arc: " + CARD_ARC + "; background: " + hex(SURFACE)
                + "; border: 12,16,12,16," + hex(BORDER) + ",1," + CARD_ARC);
        Container parent = card.getParent();
        if (parent != null) {
            parent.setBackground(BACKGROUND);
        }
    }

    /** Small card used for the numbers of the dashboard. */
    public static void tile(JPanel tile) {
        tile.putClientProperty(FlatClientProperties.STYLE,
                "arc: " + ARC + "; background: " + hex(SURFACE_SOFT)
                + "; border: 8,12,8,12," + hex(BORDER) + ",1," + ARC);
    }

    /** Side menu: white panel separated from the content by a thin line on its right side. */
    public static void sidebar(JPanel sidebar) {
        sidebar.setBackground(SURFACE);
        sidebar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, BORDER),
                BorderFactory.createEmptyBorder(4, 0, 4, 12)));
    }

    /** Big title at the top of a screen. */
    public static void title(JLabel label) {
        label.putClientProperty(FlatClientProperties.STYLE_CLASS, "h1");
        label.setForeground(TEXT);
    }

    /** Title of a section inside a screen. */
    public static void subtitle(JLabel label) {
        label.putClientProperty(FlatClientProperties.STYLE_CLASS, "h3");
        label.setForeground(TEXT);
    }

    /** Very large text, used by the clock. */
    public static void display(JLabel label) {
        label.putClientProperty(FlatClientProperties.STYLE_CLASS, "h00");
        label.setForeground(TEXT);
    }

    /** Large number, used in the dashboard tiles. */
    public static void number(JLabel label) {
        label.putClientProperty(FlatClientProperties.STYLE_CLASS, "h0");
        label.setForeground(TEXT);
    }

    /** Secondary text in gray. */
    public static void muted(JLabel label) {
        label.setForeground(MUTED);
    }

    /** Link-like label (for example "Forgot password?"). */
    public static void link(JLabel label) {
        label.setForeground(ACCENT);
    }

    /** The main action of a screen: filled with the accent color. */
    public static void primary(JButton button) {
        button.putClientProperty(FlatClientProperties.STYLE,
                "background: " + hex(ACCENT) + "; foreground: #FFFFFF"
                + "; borderColor: " + hex(ACCENT) + "; focusedBorderColor: " + hex(ACCENT_PRESSED)
                + "; focusedBackground: " + hex(ACCENT)
                + "; hoverBackground: " + hex(ACCENT_HOVER) + "; hoverBorderColor: " + hex(ACCENT_HOVER)
                + "; pressedBackground: " + hex(ACCENT_PRESSED) + "; font: bold");
    }

    /** Button of the side menu: no border, text aligned to the left. */
    public static void navigation(JButton button) {
        button.putClientProperty(FlatClientProperties.BUTTON_TYPE, FlatClientProperties.BUTTON_TYPE_BORDERLESS);
        button.setHorizontalAlignment(SwingConstants.LEADING);
    }

    /**
     * Fits the window to its content after the theme changed the sizes and keeps that
     * size as the minimum, so the screen can grow but never cuts its content.
     */
    public static void fitWindow(Window window) {
        window.setMinimumSize(null);
        window.pack();
        window.setMinimumSize(window.getSize());
    }

    private static String hex(Color color) {
        return String.format("#%02X%02X%02X", color.getRed(), color.getGreen(), color.getBlue());
    }
}
