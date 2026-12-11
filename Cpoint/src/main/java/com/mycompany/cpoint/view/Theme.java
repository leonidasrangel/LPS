package com.mycompany.cpoint.view;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.fonts.roboto.FlatRobotoFont;
import com.formdev.flatlaf.icons.FlatSearchIcon;
import com.formdev.flatlaf.ui.FlatLineBorder;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.GraphicsEnvironment;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.FilteredImageSource;
import java.awt.image.RGBImageFilter;
import java.util.HashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.AbstractBorder;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.table.TableCellRenderer;

/**
 * Look of the whole application, inspired by Material Dashboard.
 *
 * It installs FlatLaf with the Roboto font, a light gray background, white cards
 * with soft shadows, a dark gradient side menu and blue gradient headers. Each
 * screen calls the helpers below to style its card, title, buttons and tables.
 * Colors live only here, so the look can be changed in one place.
 */
public final class Theme {

    // Base colors
    public static final Color BACKGROUND = new Color(0xF0, 0xF2, 0xF5);
    public static final Color SURFACE = new Color(0xFF, 0xFF, 0xFF);
    public static final Color TEXT = new Color(0x34, 0x47, 0x67);
    public static final Color MUTED = new Color(0x7B, 0x80, 0x9A);
    public static final Color BORDER = new Color(0xD2, 0xD6, 0xDA);
    public static final Color LINE = new Color(0xE9, 0xEC, 0xEF);
    public static final Color SELECTION = new Color(0xE3, 0xEE, 0xFD);

    // Gradients: the first color is the light top, the second the dark bottom
    public static final Color[] INFO = {new Color(0x49, 0xA3, 0xF1), new Color(0x1A, 0x73, 0xE8)};
    public static final Color[] DARK = {new Color(0x42, 0x42, 0x4A), new Color(0x19, 0x19, 0x19)};
    public static final Color[] SUCCESS = {new Color(0x66, 0xBB, 0x6A), new Color(0x43, 0xA0, 0x47)};
    public static final Color[] PRIMARY = {new Color(0xEC, 0x40, 0x7A), new Color(0xD8, 0x1B, 0x60)};
    public static final Color[] WARNING = {new Color(0xFF, 0xA7, 0x26), new Color(0xFB, 0x8C, 0x00)};

    public static final Color ACCENT = INFO[1];
    public static final Color ACCENT_HOVER = new Color(0x16, 0x62, 0xC4);
    public static final Color ACCENT_PRESSED = new Color(0x12, 0x52, 0xA3);

    private static final int SHADOW = 8;
    private static final int CARD_RADIUS = 12;
    private static final int SCROLL_STEP = 16;
    private static final int MIN_WINDOW_WIDTH = 480;
    private static final int MIN_WINDOW_HEIGHT = 360;
    private static final String PAGE_BUTTON = "arc: 999; margin: 0,0,0,0; foreground: " + hex(MUTED)
            + "; borderColor: " + hex(LINE) + "; hoverBorderColor: " + hex(BORDER)
            + "; hoverBackground: " + hex(BACKGROUND) + "; disabledBorderColor: " + hex(LINE)
            + "; disabledBackground: " + hex(SURFACE);

    private Theme() {
    }

    /** Must run once, before the first screen is created. */
    public static void install() {
        FlatRobotoFont.install();
        FlatLaf.setPreferredFontFamily(FlatRobotoFont.FAMILY);
        FlatLaf.setPreferredLightFontFamily(FlatRobotoFont.FAMILY_LIGHT);
        FlatLaf.setPreferredSemiboldFontFamily(FlatRobotoFont.FAMILY_SEMIBOLD);

        Map<String, String> variables = new HashMap<>();
        variables.put("@accentColor", hex(ACCENT));
        variables.put("@background", hex(BACKGROUND));
        variables.put("@foreground", hex(TEXT));
        variables.put("@componentMargin", "5,10,5,10");
        variables.put("defaultFont", "+1");
        FlatLaf.setGlobalExtraDefaults(variables);
        FlatLightLaf.setup();

        // Rounded corners
        UIManager.put("Button.arc", 8);
        UIManager.put("Component.arc", 6);
        UIManager.put("TextComponent.arc", 6);
        UIManager.put("CheckBox.arc", 4);
        UIManager.put("ScrollPane.arc", 8);

        // Inputs: light outline, blue when focused
        UIManager.put("Component.focusWidth", 1);
        UIManager.put("Component.innerFocusWidth", 0);
        UIManager.put("Component.borderColor", BORDER);
        UIManager.put("Component.disabledBorderColor", LINE);
        UIManager.put("Component.focusedBorderColor", ACCENT);
        UIManager.put("Component.focusColor", new Color(0x1A, 0x73, 0xE8, 0x40));

        // Buttons: white with a light outline and bold text
        UIManager.put("Button.margin", new Insets(6, 16, 6, 16));
        UIManager.put("Button.innerFocusWidth", 0);
        UIManager.put("Button.background", SURFACE);
        UIManager.put("Button.foreground", TEXT);
        UIManager.put("Button.borderColor", BORDER);
        UIManager.put("Button.disabledBorderColor", LINE);
        UIManager.put("Button.hoverBorderColor", MUTED);

        // The default button (activated by Enter) looks like the main action
        UIManager.put("Button.default.background", ACCENT);
        UIManager.put("Button.default.foreground", SURFACE);
        UIManager.put("Button.default.borderColor", ACCENT);
        UIManager.put("Button.default.focusedBackground", ACCENT);
        UIManager.put("Button.default.focusedBorderColor", ACCENT_PRESSED);
        UIManager.put("Button.default.hoverBackground", ACCENT_HOVER);
        UIManager.put("Button.default.pressedBackground", ACCENT_PRESSED);
        UIManager.put("Button.default.boldText", Boolean.TRUE);

        // White surfaces inside the cards
        UIManager.put("Panel.background", SURFACE);
        UIManager.put("OptionPane.background", SURFACE);
        UIManager.put("TextField.background", SURFACE);
        UIManager.put("PasswordField.background", SURFACE);
        UIManager.put("TextArea.background", SURFACE);
        UIManager.put("ComboBox.background", SURFACE);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Label.disabledForeground", MUTED);

        // Tables: tall rows, horizontal lines only
        UIManager.put("Table.rowHeight", 36);
        UIManager.put("Table.showHorizontalLines", Boolean.TRUE);
        UIManager.put("Table.showVerticalLines", Boolean.FALSE);
        UIManager.put("Table.intercellSpacing", new Dimension(0, 1));
        UIManager.put("Table.cellMargins", new Insets(2, 14, 2, 14));
        UIManager.put("Table.gridColor", LINE);
        UIManager.put("Table.background", SURFACE);
        UIManager.put("Table.foreground", TEXT);
        UIManager.put("Table.selectionBackground", SELECTION);
        UIManager.put("Table.selectionForeground", TEXT);
        UIManager.put("Table.selectionInactiveBackground", SELECTION);
        UIManager.put("Table.selectionInactiveForeground", TEXT);
        UIManager.put("TableHeader.height", 36);
        UIManager.put("TableHeader.cellMargins", new Insets(2, 14, 2, 14));
        UIManager.put("TableHeader.background", SURFACE);
        UIManager.put("TableHeader.foreground", MUTED);
        UIManager.put("TableHeader.separatorColor", SURFACE);
        UIManager.put("TableHeader.bottomSeparatorColor", LINE);
        UIManager.put("ScrollPane.background", SURFACE);

        // Slim scroll bars
        UIManager.put("ScrollBar.width", 10);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ScrollBar.thumbInsets", new Insets(2, 2, 2, 2));
        UIManager.put("ScrollBar.track", SURFACE);

        UIManager.put("TitlePane.unifiedBackground", Boolean.TRUE);
    }

    // ------------------------------------------------------------------ screens

    /**
     * White card with a soft shadow. The window around it turns light gray, the
     * panels inside become transparent and the tables get the table style.
     * When the screen later calls {@link #title(JLabel)}, a blue gradient header
     * floats behind the title, as in Material Dashboard.
     */
    public static void card(JPanel card) {
        card.putClientProperty(FlatClientProperties.STYLE, null);
        card.setOpaque(false);
        card.setBorder(new CardBorder());
        Container parent = card.getParent();
        if (parent != null) {
            parent.setBackground(BACKGROUND);
        }
        prepareContent(card);
    }

    /** Page without a card (the dashboard): gray background and transparent panels. */
    public static void page(JPanel page) {
        page.putClientProperty(FlatClientProperties.STYLE, null);
        page.setOpaque(false);
        page.setBorder(null);
        Container parent = page.getParent();
        if (parent != null) {
            parent.setBackground(BACKGROUND);
        }
        prepareContent(page);
    }

    /** Title of a screen: white bold text on the blue header of its card. */
    public static void title(JLabel label) {
        label.putClientProperty(FlatClientProperties.STYLE_CLASS, null);
        label.putClientProperty(FlatClientProperties.STYLE, "font: +6 bold");
        label.setForeground(SURFACE);
        label.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        Container parent = label.getParent();
        while (parent != null) {
            if (parent instanceof JComponent) {
                Border border = ((JComponent) parent).getBorder();
                if (border instanceof CardBorder) {
                    ((CardBorder) border).setHeader(label);
                    ((JComponent) parent).revalidate();
                    return;
                }
            }
            parent = parent.getParent();
        }
    }

    /** Title of a page without a card: dark bold text on the gray background. */
    public static void pageTitle(JLabel label) {
        label.putClientProperty(FlatClientProperties.STYLE_CLASS, null);
        label.putClientProperty(FlatClientProperties.STYLE, "font: +6 bold");
        label.setForeground(TEXT);
    }

    /** Title of a section inside a screen. */
    public static void subtitle(JLabel label) {
        label.putClientProperty(FlatClientProperties.STYLE_CLASS, null);
        label.putClientProperty(FlatClientProperties.STYLE, "font: +2 bold");
        label.setForeground(TEXT);
    }

    /** Very large text, used by the clock. */
    public static void display(JLabel label) {
        label.putClientProperty(FlatClientProperties.STYLE_CLASS, null);
        label.putClientProperty(FlatClientProperties.STYLE, "font: +30 bold");
        label.setForeground(TEXT);
    }

    /** Large number, used in the dashboard tiles. */
    public static void number(JLabel label) {
        label.putClientProperty(FlatClientProperties.STYLE_CLASS, null);
        label.putClientProperty(FlatClientProperties.STYLE, "font: +11 bold");
        label.setForeground(TEXT);
    }

    /** Secondary text in gray. */
    public static void muted(JLabel label) {
        label.setForeground(MUTED);
    }

    /** Link-like label (for example "Forgot password?"). */
    public static void link(JLabel label) {
        label.putClientProperty(FlatClientProperties.STYLE, "font: bold");
        label.setForeground(ACCENT);
    }

    /** Icon that sits on a blue or dark background: painted white. */
    public static void whiteIcon(JLabel label) {
        label.setIcon(white(label.getIcon()));
        label.setForeground(SURFACE);
    }

    /** The main action of a screen: blue, bold and in capital letters. */
    public static void primary(JButton button) {
        button.setText(button.getText().toUpperCase());
        button.putClientProperty(FlatClientProperties.STYLE,
                "background: " + hex(ACCENT) + "; foreground: #FFFFFF"
                + "; borderColor: " + hex(ACCENT) + "; focusedBorderColor: " + hex(ACCENT_PRESSED)
                + "; focusedBackground: " + hex(ACCENT)
                + "; hoverBackground: " + hex(ACCENT_HOVER) + "; hoverBorderColor: " + hex(ACCENT_HOVER)
                + "; pressedBackground: " + hex(ACCENT_PRESSED) + "; font: bold");
    }

    /** Group of fields with a title: thin rounded line and the title in the theme style. */
    public static void section(JPanel panel) {
        Border border = panel.getBorder();
        if (border instanceof TitledBorder) {
            TitledBorder titled = (TitledBorder) border;
            Font font = UIManager.getFont("defaultFont");
            titled.setTitleFont(font.deriveFont(Font.BOLD, font.getSize2D() + 1f));
            titled.setTitleColor(TEXT);
            titled.setBorder(new FlatLineBorder(new Insets(1, 1, 1, 1), LINE, 1, 8));
        }
    }

    // ------------------------------------------------------------------ tables

    /** Search box with a magnifier icon, a hint inside and a button that clears the text. */
    public static void searchField(JTextField field, String hint) {
        field.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, hint);
        field.putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, new FlatSearchIcon());
        field.putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, Boolean.TRUE);
    }

    /** Round button with the number of a table page; the current page is blue. */
    public static void pageButton(JButton button, boolean current) {
        String style;
        if (current) {
            style = PAGE_BUTTON + "; background: " + hex(ACCENT) + "; foreground: #FFFFFF"
                    + "; borderColor: " + hex(ACCENT) + "; focusedBackground: " + hex(ACCENT)
                    + "; hoverBackground: " + hex(ACCENT_HOVER) + "; hoverBorderColor: " + hex(ACCENT_HOVER)
                    + "; font: bold";
        } else {
            style = PAGE_BUTTON;
        }
        button.putClientProperty(FlatClientProperties.STYLE, style);
        button.setPreferredSize(new Dimension(32, 32));
    }

    /** Round button with the arrow to the previous or the next table page. */
    public static void pageArrow(JButton button) {
        button.putClientProperty(FlatClientProperties.STYLE, PAGE_BUTTON + "; font: +5");
        button.setPreferredSize(new Dimension(32, 32));
    }

    // ------------------------------------------------------------------ dashboard

    /**
     * Dark gradient side menu that floats over the gray background. The menu is
     * inside a scroll pane, so when the window is short the buttons scroll and
     * none of them is hidden. The gradient is painted around the scroll pane, so
     * it stays still while the buttons move.
     */
    public static void sidebar(JScrollPane scroll) {
        scroll.setOpaque(false);
        scroll.setBorder(new GradientBorder(DARK, CARD_RADIUS, new Insets(12, 12, 12, 4)));
        scroll.setViewportBorder(null);
        scroll.getViewport().setOpaque(false);
        Component menu = scroll.getViewport().getView();
        if (menu instanceof JComponent) {
            ((JComponent) menu).putClientProperty(FlatClientProperties.STYLE, null);
            ((JComponent) menu).setOpaque(false);
            ((JComponent) menu).setBorder(null);
        }

        // the vertical bar always takes its place, so the menu width never changes;
        // it is transparent and its thumb only appears when there is something to scroll
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        JScrollBar bar = scroll.getVerticalScrollBar();
        bar.setOpaque(false);
        bar.setUnitIncrement(SCROLL_STEP);
        bar.putClientProperty(FlatClientProperties.STYLE,
                "width: 8; track: #00000000; hoverTrackColor: #00000000; pressedTrackColor: #00000000"
                + "; thumb: #FFFFFF40; hoverThumbColor: #FFFFFF66; pressedThumbColor: #FFFFFF80");
    }

    /** Button of the side menu: white text on the dark menu, aligned to the left. */
    public static void navigation(JButton button) {
        button.putClientProperty(FlatClientProperties.BUTTON_TYPE, FlatClientProperties.BUTTON_TYPE_BORDERLESS);
        button.putClientProperty(FlatClientProperties.STYLE,
                "foreground: #FFFFFF; toolbar.hoverBackground: #FFFFFF1F; toolbar.pressedBackground: #FFFFFF33");
        button.setHorizontalAlignment(SwingConstants.LEADING);
    }

    /** Button of the side menu for the screen that is open: blue and bold. */
    public static void activeNavigation(JButton button) {
        button.putClientProperty(FlatClientProperties.BUTTON_TYPE, null);
        button.putClientProperty(FlatClientProperties.STYLE,
                "background: " + hex(ACCENT) + "; foreground: #FFFFFF; borderColor: " + hex(ACCENT)
                + "; focusedBorderColor: " + hex(ACCENT) + "; focusedBackground: " + hex(ACCENT)
                + "; hoverBackground: " + hex(ACCENT_HOVER) + "; hoverBorderColor: " + hex(ACCENT_HOVER)
                + "; font: bold");
        button.setHorizontalAlignment(SwingConstants.LEADING);
    }

    /** Small white card with a shadow, used for the numbers of the dashboard. */
    public static void tile(JPanel tile) {
        tile.putClientProperty(FlatClientProperties.STYLE, null);
        tile.setOpaque(false);
        tile.setBorder(new CardBorder());
    }

    /** Puts the icon of a label inside a square with a colored gradient, like the dashboard tiles. */
    public static void badge(JLabel label, Color[] gradient) {
        label.setIcon(new BadgeIcon(white(label.getIcon()), gradient));
    }

    /** A table, with its search box and pages, inside its own white card (used on pages without a card). */
    public static void tableCard(TablePager pager) {
        pager.getPanel().setBorder(new CardBorder());
        pager.getScrollPane().setBorder(BorderFactory.createEmptyBorder());
        pager.getScrollPane().getViewport().setBackground(SURFACE);
    }

    // ------------------------------------------------------------------ windows

    /**
     * Fits the window to its content after the theme changed the sizes.
     *
     * When the window fits on the screen, its size becomes the minimum, so it can
     * grow but never cuts its content. When the screen of the computer is smaller
     * than the window (a notebook, or Windows with a large zoom), the window takes
     * the size of the screen and its content goes inside a scroll pane, so the
     * bottom of the window can still be reached.
     */
    public static void fitWindow(Window window) {
        window.setMinimumSize(null);
        window.pack();

        Rectangle screen = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        int width = window.getWidth();
        int height = window.getHeight();
        if (width <= screen.width && height <= screen.height) {
            window.setMinimumSize(window.getSize());
            return;
        }

        int bar = UIManager.getInt("ScrollBar.width");
        if (height > screen.height) {
            // a vertical bar will appear, so the window gets wider to make room for it
            height = screen.height;
            width = width + bar;
        }
        if (width > screen.width) {
            width = screen.width;
        }
        if (window instanceof JFrame) {
            scrollContent((JFrame) window);
        }
        window.setSize(width, height);
        window.setMinimumSize(new Dimension(Math.min(width, MIN_WINDOW_WIDTH), Math.min(height, MIN_WINDOW_HEIGHT)));
    }

    // ------------------------------------------------------------------ internals

    /** Puts the content of the window inside a scroll pane with no border. */
    private static void scrollContent(JFrame frame) {
        Container content = frame.getContentPane();
        if (content instanceof JScrollPane) {
            return;
        }
        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(content.getBackground());
        scroll.getVerticalScrollBar().setUnitIncrement(SCROLL_STEP);
        scroll.getHorizontalScrollBar().setUnitIncrement(SCROLL_STEP);
        frame.setContentPane(scroll);
    }

    /** Inner panels become transparent and every table gets the Material style. */
    private static void prepareContent(Container container) {
        Component[] children = container.getComponents();
        for (int i = 0; i < children.length; i++) {
            Component child = children[i];
            if (child instanceof JPanel) {
                ((JPanel) child).setOpaque(false);
            }
            if (child instanceof JTable) {
                styleTable((JTable) child);
            }
            if (child instanceof Container) {
                prepareContent((Container) child);
            }
        }
    }

    private static void styleTable(JTable table) {
        if (table.getTableHeader() == null) {
            return;
        }
        TableCellRenderer current = table.getTableHeader().getDefaultRenderer();
        if (!(current instanceof HeaderRenderer)) {
            table.getTableHeader().setDefaultRenderer(new HeaderRenderer(current));
        }
    }

    private static Icon white(Icon icon) {
        if (!(icon instanceof ImageIcon)) {
            return icon;
        }
        Image image = ((ImageIcon) icon).getImage();
        Image whiteImage = Toolkit.getDefaultToolkit().createImage(
                new FilteredImageSource(image.getSource(), new WhiteFilter()));
        return new ImageIcon(whiteImage);
    }

    private static Graphics2D smooth(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        return g2;
    }

    /** Soft shadow made of a few transparent rounded rectangles, each one a pixel larger. */
    private static void shadow(Graphics2D g2, float x, float y, float w, float h, int radius,
            Color color, int size, int offsetY) {
        for (int i = size; i >= 1; i--) {
            g2.setColor(color);
            g2.fill(new RoundRectangle2D.Float(x - i, y - i + offsetY, w + 2 * i, h + 2 * i,
                    2 * (radius + i), 2 * (radius + i)));
        }
    }

    private static String hex(Color color) {
        return String.format("#%02X%02X%02X", color.getRed(), color.getGreen(), color.getBlue());
    }

    /**
     * Border that paints a white card with a soft shadow and, when the card has a
     * header label, a blue gradient band behind it that floats over the card top.
     */
    private static final class CardBorder extends AbstractBorder {

        private static final Color CARD_SHADOW = new Color(0, 0, 0, 5);
        private static final Color HEADER_SHADOW = new Color(0x1A, 0x73, 0xE8, 10);

        private JComponent header;

        void setHeader(JComponent header) {
            this.header = header;
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return getBorderInsets(c, new Insets(0, 0, 0, 0));
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.left = SHADOW + 20;
            insets.right = SHADOW + 20;
            insets.bottom = SHADOW + 12;
            if (header != null) {
                insets.top = 8;
            } else {
                insets.top = SHADOW + 10;
            }
            return insets;
        }

        @Override
        public boolean isBorderOpaque() {
            return false;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = smooth(g);
            float bodyX = x + SHADOW;
            float bodyWidth = width - 2 * SHADOW;
            float bodyY = y + SHADOW - 2;
            Rectangle title = null;
            if (header != null && header.getParent() != null && header.isVisible()) {
                title = SwingUtilities.convertRectangle(header.getParent(), header.getBounds(), c);
            }
            float bandTop = 0;
            float bandHeight = 0;
            float bandX = bodyX + 14;
            if (title != null) {
                // the band is centered on the text of the title, with some room around it
                int textHeight = header.getFontMetrics(header.getFont()).getHeight();
                float centerY = title.y + title.height / 2f;
                bandTop = Math.max(y, centerY - textHeight / 2f - 14);
                bandHeight = centerY + textHeight / 2f + 14 - bandTop;
                bandX = Math.max(bodyX + 8, Math.min(bodyX + 14, title.x - 18));
                bodyY = bandTop + 22;
            }
            float bodyHeight = y + height - SHADOW - bodyY;
            shadow(g2, bodyX, bodyY, bodyWidth, bodyHeight, CARD_RADIUS, CARD_SHADOW, 6, 2);
            g2.setColor(SURFACE);
            g2.fill(new RoundRectangle2D.Float(bodyX, bodyY, bodyWidth, bodyHeight,
                    2 * CARD_RADIUS, 2 * CARD_RADIUS));
            if (title != null) {
                float bandWidth = bodyX + bodyWidth - (bandX - bodyX) - bandX;
                shadow(g2, bandX, bandTop, bandWidth, bandHeight, 10, HEADER_SHADOW, 6, 4);
                g2.setPaint(new GradientPaint(bandX + bandWidth, bandTop, INFO[0],
                        bandX, bandTop + bandHeight, INFO[1]));
                g2.fill(new RoundRectangle2D.Float(bandX, bandTop, bandWidth, bandHeight, 20, 20));
            }
            g2.dispose();
        }
    }

    /** Border that fills its component with a rounded gradient and a shadow (side menu). */
    private static final class GradientBorder extends AbstractBorder {

        private static final Color MENU_SHADOW = new Color(0, 0, 0, 6);

        private final Color[] gradient;
        private final int radius;
        private final Insets padding;

        GradientBorder(Color[] gradient, int radius, Insets padding) {
            this.gradient = gradient;
            this.radius = radius;
            this.padding = padding;
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return getBorderInsets(c, new Insets(0, 0, 0, 0));
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.top = SHADOW + padding.top;
            insets.left = SHADOW + padding.left;
            insets.bottom = SHADOW + padding.bottom;
            insets.right = SHADOW + padding.right;
            return insets;
        }

        @Override
        public boolean isBorderOpaque() {
            return false;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = smooth(g);
            float fx = x + SHADOW;
            float fy = y + SHADOW - 2;
            float fw = width - 2 * SHADOW;
            float fh = height - 2 * SHADOW;
            shadow(g2, fx, fy, fw, fh, radius, MENU_SHADOW, 6, 3);
            g2.setPaint(new GradientPaint(fx + fw, fy, gradient[0], fx, fy + fh, gradient[1]));
            g2.fill(new RoundRectangle2D.Float(fx, fy, fw, fh, 2 * radius, 2 * radius));
            g2.dispose();
        }
    }

    /** Icon inside a rounded square filled with a gradient (dashboard tiles). */
    private static final class BadgeIcon implements Icon {

        private static final int SIZE = 46;
        private static final int MARGIN = 5;

        private final Icon icon;
        private final Color[] gradient;

        BadgeIcon(Icon icon, Color[] gradient) {
            this.icon = icon;
            this.gradient = gradient;
        }

        @Override
        public int getIconWidth() {
            return SIZE + 2 * MARGIN;
        }

        @Override
        public int getIconHeight() {
            return SIZE + 2 * MARGIN;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = smooth(g);
            float bx = x + MARGIN;
            float by = y + MARGIN - 1;
            Color shadowColor = new Color(gradient[1].getRed(), gradient[1].getGreen(), gradient[1].getBlue(), 14);
            shadow(g2, bx, by, SIZE, SIZE, 10, shadowColor, 4, 3);
            g2.setPaint(new GradientPaint(bx + SIZE, by, gradient[0], bx, by + SIZE, gradient[1]));
            g2.fill(new RoundRectangle2D.Float(bx, by, SIZE, SIZE, 20, 20));
            g2.dispose();
            if (icon != null) {
                int ix = x + MARGIN + (SIZE - icon.getIconWidth()) / 2;
                int iy = y + MARGIN - 1 + (SIZE - icon.getIconHeight()) / 2;
                icon.paintIcon(c, g, ix, iy);
            }
        }
    }

    /** Table header in small bold capital letters, aligned to the left. */
    private static final class HeaderRenderer implements TableCellRenderer {

        private final TableCellRenderer delegate;

        HeaderRenderer(TableCellRenderer delegate) {
            this.delegate = delegate;
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {
            String text = "";
            if (value != null) {
                text = value.toString().toUpperCase();
            }
            Component component = delegate.getTableCellRendererComponent(table, text, isSelected, hasFocus, row, column);
            Font font = table.getTableHeader().getFont();
            component.setFont(font.deriveFont(Font.BOLD, font.getSize2D() - 1f));
            component.setForeground(MUTED);
            if (component instanceof JLabel) {
                ((JLabel) component).setHorizontalAlignment(SwingConstants.LEADING);
            }
            return component;
        }
    }

    /** Turns dark pixels into white and light pixels into transparent ones. */
    private static final class WhiteFilter extends RGBImageFilter {

        WhiteFilter() {
            canFilterIndexColorModel = true;
        }

        @Override
        public int filterRGB(int x, int y, int rgb) {
            int alpha = (rgb >>> 24) & 0xFF;
            int red = (rgb >> 16) & 0xFF;
            int green = (rgb >> 8) & 0xFF;
            int blue = rgb & 0xFF;
            int luminance = (red * 30 + green * 59 + blue * 11) / 100;
            int darkness = 200 - luminance;
            if (darkness < 0) {
                darkness = 0;
            }
            int newAlpha = alpha * darkness / 200;
            return (newAlpha << 24) | 0x00FFFFFF;
        }
    }
}
