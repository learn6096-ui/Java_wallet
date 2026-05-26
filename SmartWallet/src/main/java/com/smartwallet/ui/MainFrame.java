package com.smartwallet.ui;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("SmartWallet - Modern Finance Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1100, 700));
        setLocationRelativeTo(null);

        // Set the Modern Flat Look and Feel
        try {
            FlatLightLaf.setup();
        } catch (Exception e) {
            e.printStackTrace();
        }

        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(45, 52, 54));
        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel(" 💸 SmartWallet ");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("SansSerif", Font.BOLD, 20));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        logo.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        sidebar.add(logo);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setTabPlacement(JTabbedPane.TOP);

        DashboardPanel dashboard = new DashboardPanel();
        HistoryPanel history = new HistoryPanel();
        BudgetPanel budgets = new BudgetPanel();

        // Wire the 'Add' action to update other panels
        Runnable updateAll = () -> {
            dashboard.refreshData();
            history.refreshData();
            budgets.refreshData();
        };

        AddTransactionPanel addPanel = new AddTransactionPanel(updateAll);
        
        tabbedPane.addTab("🏠 Dashboard", dashboard);
        tabbedPane.addTab("➕ Add", addPanel);
        tabbedPane.addTab("📋 History", history);
        tabbedPane.addTab("🎯 Budgets", budgets);

        add(sidebar, BorderLayout.WEST);
        add(tabbedPane, BorderLayout.CENTER);

        // Initial Load
        updateAll.run();
    }
}

