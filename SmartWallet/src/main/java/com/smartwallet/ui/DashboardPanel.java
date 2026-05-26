package com.smartwallet.ui;

import com.smartwallet.data.FileManager;
import com.smartwallet.model.Transaction;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DashboardPanel extends JPanel {
    private final JLabel lblBalance = new JLabel("₹ 0.00");
    private final JLabel lblIncome = new JLabel("₹ 0.00");
    private final JLabel lblExpense = new JLabel("₹ 0.00");
    private ChartPanel chartPanel;

    public DashboardPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top Summary Cards
        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        cardsPanel.setOpaque(false);

        cardsPanel.add(createStatCard("TOTAL BALANCE", lblBalance, new Color(41, 128, 185)));
        cardsPanel.add(createStatCard("TOTAL INCOME", lblIncome, new Color(39, 174, 96)));
        cardsPanel.add(createStatCard("TOTAL EXPENSES", lblExpense, new Color(192, 57, 43)));

        add(cardsPanel, BorderLayout.NORTH);

        // Chart Area
        updateChart();
        add(chartPanel, BorderLayout.CENTER);
    }

    private JPanel createStatCard(String title, JLabel valueLabel, Color accentColor) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(Color.GRAY);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 12));

        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        valueLabel.setForeground(accentColor);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    public void refreshData() {
        List<Transaction> data = FileManager.loadTransactions();
        double totalIncome = 0, totalExpense = 0;

        for (Transaction t : data) {
            if (t.getType() == Transaction.TransactionType.INCOME) totalIncome += t.getAmount();
            else totalExpense += t.getAmount();
        }

        lblBalance.setText(String.format("₹ %.2f", totalIncome - totalExpense));
        lblIncome.setText(String.format("₹ %.2f", totalIncome));
        lblExpense.setText(String.format("₹ %.2f", totalExpense));

        updateChart();
    }

    private void updateChart() {
        List<Transaction> data = FileManager.loadTransactions();
        DefaultPieDataset dataset = new DefaultPieDataset();

        Map<String, Double> categoryTotals = data.stream()
            .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
            .collect(Collectors.groupingBy(Transaction::getCategory, Collectors.summingDouble(Transaction::getAmount)));

        categoryTotals.forEach(dataset::setValue);

        JFreeChart chart = ChartFactory.createPieChart(
            "Spending by Category",
            dataset,
            true, true, false
        );
        
        if (chartPanel == null) {
            chartPanel = new ChartPanel(chart);
            add(chartPanel, BorderLayout.CENTER);
        } else {
            chartPanel.setChart(chart);
        }
        revalidate();
        repaint();
    }
}
