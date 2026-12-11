package com.mycompany.cpoint.view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

/**
 * Search box and pages for a table: shows ten rows at a time and filters them by name.
 *
 * The screens keep filling the table model exactly as before, with every row. This
 * class only decides which of those rows appear, using a {@link TableRowSorter}
 * with a row filter. Because of that, the row the user selects is a row of the
 * screen, not of the model, so the screens convert it with
 * {@code table.convertRowIndexToModel(row)} (all of them already do).
 *
 * The search box goes above the table and the pages below it. They are created
 * here, in code, so every table of the system gets the same behavior and the forms
 * did not need new components.
 */
public final class TablePager {

    public static final int PAGE_SIZE = 10;
    private static final int VISIBLE_PAGES = 5;

    private final JTable table;
    private final JScrollPane scroll;
    private final int[] searchColumns;
    private final TableRowSorter<TableModel> sorter;

    private final JPanel panel = new JPanel(new BorderLayout(0, 10));
    private final JTextField txtSearch = new JTextField(20);
    private final JLabel lblSummary = new JLabel();
    private final JPanel pnlPages = new JPanel(new FlowLayout(FlowLayout.TRAILING, 4, 0));

    private int page;
    private boolean refreshScheduled;

    private TablePager(JTable table, String hint, int[] searchColumns) {
        this.table = table;
        this.searchColumns = searchColumns;
        this.scroll = (JScrollPane) SwingUtilities.getAncestorOfClass(JScrollPane.class, table);

        sorter = new TableRowSorter<>(table.getModel());
        table.setRowSorter(sorter);
        disableSorting();

        Theme.searchField(txtSearch, hint);
        Theme.muted(lblSummary);
        txtSearch.getDocument().addDocumentListener(new SearchListener());
        table.getModel().addTableModelListener(new ModelListener());

        JPanel searchBar = new JPanel(new BorderLayout());
        searchBar.setOpaque(false);
        searchBar.add(txtSearch, BorderLayout.LINE_START);

        JPanel pagesBar = new JPanel(new BorderLayout(12, 0));
        pagesBar.setOpaque(false);
        pnlPages.setOpaque(false);
        pagesBar.add(lblSummary, BorderLayout.CENTER);
        pagesBar.add(pnlPages, BorderLayout.LINE_END);

        // the panel takes the place of the scroll pane in the screen, then receives it
        placeInstead(scroll.getParent(), scroll, panel);
        panel.setOpaque(false);
        panel.add(searchBar, BorderLayout.PAGE_START);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(pagesBar, BorderLayout.PAGE_END);
    }

    /**
     * Adds the search box and the pages to a table that is inside a scroll pane.
     *
     * @param table the table of the screen
     * @param hint the text shown in the empty search box, for example "Search by name"
     * @param searchColumns the columns compared with the search; none means all columns
     * @return the pager, in case the screen needs its panel
     */
    public static TablePager install(JTable table, String hint, int... searchColumns) {
        TablePager pager = new TablePager(table, hint, searchColumns);
        pager.refresh();
        return pager;
    }

    /** Panel with the search box, the table and the pages. */
    public JPanel getPanel() {
        return panel;
    }

    /** Scroll pane of the table. */
    public JScrollPane getScrollPane() {
        return scroll;
    }

    /**
     * Works out which rows match the search, shows only the rows of the current page
     * and updates the text "Showing 1-10 of 23" and the page buttons.
     */
    private void refresh() {
        refreshScheduled = false;
        disableSorting();
        TableModel model = table.getModel();
        String query = normalize(txtSearch.getText());

        List<Integer> matches = new ArrayList<>();
        for (int row = 0; row < model.getRowCount(); row++) {
            if (query.isEmpty() || normalize(searchText(model, row)).contains(query)) {
                matches.add(row);
            }
        }

        int pageCount = (matches.size() + PAGE_SIZE - 1) / PAGE_SIZE;
        if (pageCount < 1) {
            pageCount = 1;
        }
        if (page > pageCount - 1) {
            page = pageCount - 1;
        }

        int first = page * PAGE_SIZE;
        int last = Math.min(matches.size(), first + PAGE_SIZE);
        boolean[] visible = new boolean[model.getRowCount()];
        for (int i = first; i < last; i++) {
            visible[matches.get(i)] = true;
        }
        sorter.setRowFilter(new PageFilter(visible));

        showSummary(first, last, matches.size());
        showPageButtons(pageCount);
    }

    private void showSummary(int first, int last, int total) {
        if (total == 0) {
            lblSummary.setText("No records found");
        } else {
            lblSummary.setText("Showing " + (first + 1) + "\u2013" + last + " of " + total);
        }
    }

    /** Previous button, up to five page numbers around the current page and next button. */
    private void showPageButtons(int pageCount) {
        pnlPages.removeAll();
        pnlPages.add(createArrowButton("\u2039", page - 1, page > 0));

        int start = page - VISIBLE_PAGES / 2;
        if (start > pageCount - VISIBLE_PAGES) {
            start = pageCount - VISIBLE_PAGES;
        }
        if (start < 0) {
            start = 0;
        }
        int end = Math.min(pageCount, start + VISIBLE_PAGES);
        for (int i = start; i < end; i++) {
            pnlPages.add(createPageButton(String.valueOf(i + 1), i, true, i == page));
        }

        pnlPages.add(createArrowButton("\u203A", page + 1, page < pageCount - 1));
        pnlPages.revalidate();
        pnlPages.repaint();
    }

    private JButton createPageButton(String text, int targetPage, boolean enabled, boolean current) {
        JButton button = new JButton(text);
        Theme.pageButton(button, current);
        button.setEnabled(enabled);
        button.setFocusable(false);
        button.addActionListener(new PageAction(targetPage));
        return button;
    }

    private JButton createArrowButton(String arrow, int targetPage, boolean enabled) {
        JButton button = new JButton(arrow);
        Theme.pageArrow(button);
        button.setEnabled(enabled);
        button.setFocusable(false);
        button.addActionListener(new PageAction(targetPage));
        return button;
    }

    /** Text of the searched columns of a row, joined by spaces (so "ana souza" finds first and last name). */
    private String searchText(TableModel model, int row) {
        StringBuilder text = new StringBuilder();
        if (searchColumns.length == 0) {
            for (int column = 0; column < model.getColumnCount(); column++) {
                appendValue(text, model.getValueAt(row, column));
            }
        } else {
            for (int i = 0; i < searchColumns.length; i++) {
                appendValue(text, model.getValueAt(row, searchColumns[i]));
            }
        }
        return text.toString();
    }

    private static void appendValue(StringBuilder text, Object value) {
        if (value != null) {
            text.append(value).append(' ');
        }
    }

    /** Lower case, without accents and extra spaces, so "Joao" finds "João". */
    private static String normalize(String text) {
        String withoutAccents = Normalizer.normalize(text, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        return withoutAccents.replaceAll("\\s+", " ").trim().toLowerCase(Locale.ROOT);
    }

    /**
     * Pages follow the order the screen filled the model, so clicking a column
     * header does not sort the table.
     */
    private void disableSorting() {
        for (int column = 0; column < table.getModel().getColumnCount(); column++) {
            sorter.setSortable(column, false);
        }
    }

    private void scheduleRefresh() {
        if (!refreshScheduled) {
            refreshScheduled = true;
            SwingUtilities.invokeLater(new RefreshTask());
        }
    }

    /** Puts a component in the exact place of another one, keeping its layout settings. */
    private static void placeInstead(Container parent, Component old, Component replacement) {
        LayoutManager layout = parent.getLayout();
        if (layout instanceof GroupLayout) {
            ((GroupLayout) layout).replace(old, replacement);
            return;
        }
        Object constraints = null;
        if (layout instanceof GridBagLayout) {
            constraints = ((GridBagLayout) layout).getConstraints(old);
        }
        if (layout instanceof BorderLayout) {
            constraints = ((BorderLayout) layout).getConstraints(old);
        }
        int index = 0;
        Component[] children = parent.getComponents();
        for (int i = 0; i < children.length; i++) {
            if (children[i] == old) {
                index = i;
            }
        }
        parent.remove(old);
        parent.add(replacement, constraints, index);
    }

    /** Shows only the model rows marked as visible. */
    private static final class PageFilter extends RowFilter<TableModel, Integer> {

        private final boolean[] visible;

        PageFilter(boolean[] visible) {
            this.visible = visible;
        }

        @Override
        public boolean include(Entry<? extends TableModel, ? extends Integer> entry) {
            int row = entry.getIdentifier();
            return row < visible.length && visible[row];
        }
    }

    /** Every letter typed in the search box goes back to the first page. */
    private final class SearchListener implements DocumentListener {

        @Override
        public void insertUpdate(DocumentEvent evt) {
            page = 0;
            refresh();
        }

        @Override
        public void removeUpdate(DocumentEvent evt) {
            page = 0;
            refresh();
        }

        @Override
        public void changedUpdate(DocumentEvent evt) {
            page = 0;
            refresh();
        }
    }

    /**
     * When the screen reloads the model, the pages are worked out again once,
     * after the screen has added all the rows.
     */
    private final class ModelListener implements TableModelListener {

        @Override
        public void tableChanged(TableModelEvent evt) {
            scheduleRefresh();
        }
    }

    private final class RefreshTask implements Runnable {

        @Override
        public void run() {
            refresh();
        }
    }

    private final class PageAction implements ActionListener {

        private final int targetPage;

        PageAction(int targetPage) {
            this.targetPage = targetPage;
        }

        @Override
        public void actionPerformed(ActionEvent evt) {
            page = targetPage;
            refresh();
        }
    }
}
