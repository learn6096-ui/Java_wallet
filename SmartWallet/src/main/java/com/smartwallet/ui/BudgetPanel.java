package com.smartwallet.ui;

import com.smartwallet.data.FileManager;
import com.smartwallet.model.Transaction;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BudgetPanel extends JPanel {
    public BudgetPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }

    public void refreshData() {
        removeAll();
        List<Transaction> data = FileManager.loadTransactions();
        
        // Simplified Budgeting: Hardcoded limits for demo
        Map<String, Double> limits = Map.of(
            "Food", 5000.0,
            "Rent", 15000.0,
            "Transport", 3000.0,
            "Entertainment", 2000.0,
            "Health", 2000.0,
            "Other", 5000.0
        );

        Map<String, Double> spending = data.stream()
            .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
            .collect(Collectors.groupingBy(Transaction::getCategory, Collectors.summingDouble(Transaction::getAmount)));

        for (String cat : limits.keySet()) {
            double spent = spending.getOrDefault(cat, 0.0);
            double limit = limits.get(cat);
            add(createBudgetRow(cat, spent, limit));
            add(Box.createRigidArea(new Dimension(0, 10)));
        }
        
        revalidate();
        repaint();
    }

    private JPanel createBudgetRow(String category, double spent, double limit) {
        JPanel row = new JPanel(new BorderLayout(10, 10));
        row.setOpaque(false);

        JLabel label = new JLabel(category + " (₹" + spent + " / ₹" + limit + ")");
        label.setFont(new Font("SansSerif", Font.BOLD, 12));

        JProgressBar bar = new JProgressBar();
        bar.setValue((int) Math.min((spent / limit) * 100, 100));
        bar.setStringPainted(true);
        
        if (spent > limit) {
            bar.setForeground(new Color(192, 57, 43));
        } else if (spent > limit * 0.8) {
            bar.setForeground(new Color(243, 156, 18));
        } else {
            bar.setForeground(new Color(39, 174, 96));
        }

        row.add(label, BorderLayout.NORTH);
        row.add(bar, BorderLayout.CENTER);
        return row;
    }
}
