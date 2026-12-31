/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cateringsystem;
import java.io.*;
import java.util.*;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author acer
 */
public class DetailCustomerFile {
    
    private static final String FILE_NAME = "customers.txt";

    // Baca semua rekod ke dalam JTable
    public static void loadToTable(DefaultTableModel model) {
        model.setRowCount(0);
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (Scanner in = new Scanner(new FileReader(file))) {
            while (in.hasNextLine()) {
                String line = in.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                StringTokenizer st = new StringTokenizer(line, ";");
                String customerID = st.hasMoreTokens() ? st.nextToken().trim() : "";
                String Name = st.hasMoreTokens() ? st.nextToken().trim() : "";
                String PhoneNum = st.hasMoreTokens() ? st.nextToken().trim() : "";
                String Address = st.hasMoreTokens() ? st.nextToken().trim() : "";
                model.addRow(new Object[]{customerID, Name, PhoneNum, Address});
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e);
        }
    }

    // Tulis semula seluruh jadual ke customers.txt (sesuai untuk Add / Update / Delete / Save)
    public static boolean saveTable(DefaultTableModel model) {
        try (PrintWriter outPW = new PrintWriter(new FileWriter(FILE_NAME, false))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                Object idObj = model.getValueAt(i, 0);
                if (idObj == null || idObj.toString().trim().isEmpty()) {
                    continue;
                }
                String customerID= idObj.toString().trim();
                String Name = String.valueOf(model.getValueAt(i, 1)).trim();
                String PhoneNum = String.valueOf(model.getValueAt(i, 2)).trim();
                String Address = String.valueOf(model.getValueAt(i, 3)).replace("\n", " ").trim();

                outPW.println(customerID + ";" + Name + ";" + PhoneNum + ";" + Address);
            }
            if (outPW.checkError()) {
            return false;
        }

        return true;

        } catch (IOException e) {
            System.out.println("Error writing file: " + e);
            return false;
        }
    }
    
    public static boolean customerIdExists(String id) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return false;
        }
        try (Scanner in = new Scanner(new FileReader(file))) {
            while (in.hasNextLine()) {
                String line = in.nextLine().trim();
                if (line.isEmpty()) continue;
                StringTokenizer st = new StringTokenizer(line, ";");
                if (st.hasMoreTokens() && st.nextToken().trim().equalsIgnoreCase(id)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e);
        }
        return false;
    }
    
    public static String generateNextCustomerId() {
    int maxNum = 0;
    File file = new File("customers.txt");

    if (file.exists()) {
        try (Scanner in = new Scanner(new FileReader(file))) {
            while (in.hasNextLine()) {
                String line = in.nextLine().trim();
                if (line.isEmpty()) continue;

                StringTokenizer st = new StringTokenizer(line, ";");
                if (!st.hasMoreTokens()) continue;
                String id = st.nextToken().trim();

                String digits = id.replaceAll("\\D+", "");
                if (!digits.isEmpty()) {
                    int num = Integer.parseInt(digits);
                    if (num > maxNum) {
                        maxNum = num;
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error generating customer ID: " + e);
        }
    }

    return String.format("CUST%03d", maxNum + 1);
}
    
}
