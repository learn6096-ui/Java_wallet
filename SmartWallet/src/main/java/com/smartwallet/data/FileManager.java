package com.smartwallet.data;

import com.smartwallet.model.Transaction;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class FileManager {
    private static final String FILE_PATH = "data/transactions.csv";

    public static void saveTransactions(List<Transaction> transactions) {
        try {
            Path path = Paths.get(FILE_PATH);
            Files.createDirectories(path.getParent());
            try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
                for (Transaction t : transactions) {
                    writer.println(t.toString());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Transaction> loadTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        Path path = Paths.get(FILE_PATH);
        
        if (!Files.exists(path)) {
            return transactions;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    String[] parts = line.split(",");
                    if (parts.length >= 5) {
                        transactions.add(new Transaction(
                            LocalDate.parse(parts[0]),
                            Transaction.TransactionType.valueOf(parts[1]),
                            parts[2],
                            Double.parseDouble(parts[3]),
                            parts[4]
                        ));
                    }
                } catch (Exception e) {
                    System.err.println("Skipping invalid transaction line: " + line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return transactions;
    }
}
