package com.smartwallet.ui;

import com.smartwallet.data.FileManager;
import com.smartwallet.model.Transaction;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AddTransactionPanel extends JPanel {
    private final JComboBox<Transaction.TransactionType> typeCombo = new JComboBox<>(Transaction.TransactionType.values());
    private final JComboBox<String> categoryCombo = new JComboBox<>(new String[]{"Food", "Rent", "Salary", "Transport", "Entertainment", "Health", "Other"});
    private final JTextField amountField = new JTextField(15);
    private final JTextField noteField = new JTextField(15);
    private final JTextField dateField = new JTextField(LocalDate.now().toString());

    public AddTransactionPanel(Runnable onTransactionAdded) {
        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Form
        addLabelAndField("Date (YYYY-MM-DD):", dateField, gbc, 0);
        addLabelAndField("Type:", typeCombo, gbc, 1);
        addLabelAndField("Category:", categoryCombo, gbc, 2);
        addLabelAndField("Amount:", amountField, gbc, 3);
        addLabelAndField("Note:", noteField, gbc, 4);

        JButton btnAdd = new JButton("Add Transaction");
        btnAdd.setBackground(new Color(39, 174, 96));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnAdd.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        add(btnAdd, gbc);

        btnAdd.addActionListener(e -> {
            try {
                LocalDate date = LocalDate.parse(dateField.getText());
                Transaction.TransactionType type = (Transaction.TransactionType) typeCombo.getSelectedItem();
                String category = (String) categoryCombo.getSelectedItem();
                double amount = Double.parseDouble(amountField.getText());
                String note = noteField.getText();

                Transaction t = new Transaction(date, type, category, amount, note);
                
                List<Transaction> all = FileManager.loadTransactions();
                all.add(t);
                FileManager.saveTransactions(all);

                JOptionPane.showMessageDialog(this, "Transaction added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                
                // Clear fields
                amountField.setText("");
                noteField.setText("");
                
                onTransactionAdded.run();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please check Date (YYYY-MM-DD) and Amount.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void addLabelAndField(String labelText, JComponent field, GridBagConstraints gbc, int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        add(new JLabel(labelText), gbc);
        gbc.gridx = 1;
        add(field, gbc);
    }
}
