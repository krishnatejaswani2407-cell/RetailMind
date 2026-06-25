package utils;

import java.io.FileWriter;

public class FileHandler {

    public static void writeToFile(
            String data) {

        try {

            FileWriter fw =
            		new FileWriter("data/products.txt", true);

            fw.write(data + "\n");

            fw.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    public static void writeBillToFile(
            String data) {

        try {

            FileWriter fw =
            		new FileWriter("data/bills.txt", true);

            fw.write(data + "\n");

            fw.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}