/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CateringOrderingSystem;



import java.io.*;
import java.util.Scanner;
import java.util.StringTokenizer;

public class UserAccount {

    private static final String FILE_NAME = "users.txt";

    public static boolean register(String name, String staffID,
            String phoneNum, String userID, String password) {

        try {
            File file = new File(FILE_NAME);

            if (file.exists()) {
                FileReader reader = new FileReader(file);
                Scanner in = new Scanner(reader);

                while (in.hasNextLine()) {
                    String line = in.nextLine();

                    StringTokenizer st = new StringTokenizer(line, ",");

                    if (st.countTokens() == 5) {
                        st.nextToken();
                        st.nextToken();
                        st.nextToken();

                        String username = st.nextToken().trim();

                        if (username.equals(userID)) {
                            in.close();
                            reader.close();
                            return false;
                        }
                    }
                }

                in.close();
                reader.close();
            }

            FileWriter writer = new FileWriter(FILE_NAME, true);
            PrintWriter outPW = new PrintWriter(writer);

            outPW.println(name + "," + staffID + "," + phoneNum
                    + "," + userID + "," + password);

            outPW.close();
            writer.close();

            return true;

        } catch (IOException exception) {
            System.out.println("Error processing file: " + exception);
            return false;
        }
    }

    public static boolean login(String userID, String password) {

        try {
            FileReader reader = new FileReader(FILE_NAME);
            Scanner in = new Scanner(reader);

            while (in.hasNextLine()) {
                String line = in.nextLine();

                StringTokenizer st = new StringTokenizer(line, ",");

                if (st.countTokens() == 5) {
                    st.nextToken();
                    st.nextToken();
                    st.nextToken();

                    String username = st.nextToken().trim();
                    String pass = st.nextToken().trim();

                    if (username.equals(userID) &&
                        pass.equals(password)) {

                        in.close();
                        reader.close();
                        return true;
                    }
                }
            }

            in.close();
            reader.close();

        } catch (IOException exception) {
            System.out.println("Error processing file: " + exception);
        }

        return false;
    }
}

/**
 *
 * @author This PC
 */

