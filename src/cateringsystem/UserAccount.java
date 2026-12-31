/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package cateringsystem;

import java.io.*;
import java.util.Scanner;
import java.util.StringTokenizer;

public class UserAccount {

    private static final String FILE_NAME = "users.txt";

    public static boolean register(String name, String staffID,
            String phoneNum, String staffRole,
            String supervisorID, String password) {

        try {
            File file = new File(FILE_NAME);

            if (file.exists()) {
                Scanner in = new Scanner(file);

                while (in.hasNextLine()) {
                    String line = in.nextLine();

                    StringTokenizer st = new StringTokenizer(line, ",");

                    if (st.countTokens() == 6) {
                        st.nextToken();
                        String savedStaffID = st.nextToken().trim();

                        if (savedStaffID.equals(staffID)) {
                            in.close();
                            return false;
                        }
                    }
                }

                in.close();
            }

            PrintWriter outPW = new PrintWriter(
                    new FileWriter(FILE_NAME, true));

            outPW.println(name + "," + staffID + "," + phoneNum
                    + "," + staffRole + "," + supervisorID
                    + "," + password);

            outPW.close();

            return true;

        } catch (IOException exception) {
            System.out.println("Error processing file: " + exception);
            return false;
        }
    }

    public static boolean login(String staffID, String password) {

        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return false;
            }

            Scanner in = new Scanner(file);

            while (in.hasNextLine()) {
                String line = in.nextLine();

                StringTokenizer st = new StringTokenizer(line, ",");

                if (st.countTokens() == 6) {
                    st.nextToken();

                    String savedStaffID = st.nextToken().trim();

                    st.nextToken();
                    st.nextToken();
                    st.nextToken();

                    String savedPassword = st.nextToken().trim();

                    if (savedStaffID.equals(staffID)
                            && savedPassword.equals(password)) {
                        in.close();
                        return true;
                    }
                }
            }

            in.close();

        } catch (IOException exception) {
            System.out.println("Error processing file: " + exception);
        }

        return false;
    }
}
