/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cateringsystem;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class DetailTransaction {
     private static final String FILE_NAME = "transactions.txt";

    public static void save(String receiptNo, String items, String total, String pay, String balance)
            throws IOException {
        String line = receiptNo + "|" + items + "|" + total + "|" + pay + "|" + balance;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(line);
            writer.newLine();
        }
    }

    public static int getNextReceiptNumber() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return 1;
        }

        int lastNum = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length > 0 && parts[0].startsWith("RCP")) {
                    int num = Integer.parseInt(parts[0].substring(3).trim());
                    if (num > lastNum) {
                        lastNum = num;
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            return lastNum + 1;
        }
        return lastNum + 1;
    }

    public static List<String[]> readAll() throws IOException {
        List<String[]> records = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return records;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    records.add(line.split("\\|"));
                }
            }
        }
        return records;
    } 
}
