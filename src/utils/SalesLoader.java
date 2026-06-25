package utils;

import java.io.*;
import java.util.*;

public class SalesLoader {

    public static Map<String,Integer>
    loadSales() {

        Map<String,Integer> sales =
                new LinkedHashMap<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "data/sales.txt"));

            String line;

            while((line = br.readLine()) != null) {

                String[] data =
                        line.split(",");

                sales.put(
                        data[0],
                        Integer.parseInt(data[1]));
            }

            br.close();

        } catch(Exception e) {

            System.out.println(e);
        }

        return sales;
    }
}