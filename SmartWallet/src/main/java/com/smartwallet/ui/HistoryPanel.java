package com.smartwallet.ui;

import com.smartwallet.data.FileManager;
import com.smartwallet.model.Transaction;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HistoryPanel extends JPanel {
    private final JTable table = new JTable();
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{"Date", "Type", "Category", "Amount", "Note"}, 0);

    public HistoryPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        table.setModel(model);
        table.setRowHeight(30);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setFillsViewportHeight(true);

        // Custom Cell Renderer for colors
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasCellRenderer, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasCellRenderer, row, column);
                Object typeObj = table.getValueAt(row, 1);
                String type = typeObj != null ? typeObj.toString() : "";
                if ("INCOME".equals(type)) {
                    c.setForeground(new Color(39, 174, 96));
                } else if ("EXPENSE".equals(type)) {
                    c.setForeground(new Color(192, 57, 43));
                } else {
                    c.setForeground(Color.BLACK);
                }
                return c;
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnDelete = new JButton("Delete Selected");
        btnDelete.setBackground(new Color(231, 76, 60));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                List<Transaction> all = FileManager.loadTransactions();
                if (row < all.size()) {
                    all.remove(row);
                    FileManager.saveTransactions(all);
                    refreshData();
                }
            }
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);
        bottomPanel.add(btnDelete);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void refreshData() {
        model.setRowCount(0);
        List<Transaction> data = FileManager.loadTransactions();
        for (Transaction t : data) {
            model.addRow(new Object[]{t.getDate(), t.getType(), t.getCategory(), t.getAmount(), t.getNote()});
        }
    }
}
