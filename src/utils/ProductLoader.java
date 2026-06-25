package utils;

import model.Product;
import java.io.*;
import java.util.*;

public class ProductLoader {

    public static List<Product> loadProducts() {

        List<Product> products =
                new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "data/products.txt"));

            String line;

            while((line = br.readLine()) != null) {

                String[] data =
                        line.split(",");

                products.add(
                        new Product(
                                Integer.parseInt(data[0]),
                                data[1],
                                Double.parseDouble(data[2]),
                                Integer.parseInt(data[3])
                        ));
            }

            br.close();

        } catch(Exception e) {

            System.out.println(e);
        }

        return products;
    }
}