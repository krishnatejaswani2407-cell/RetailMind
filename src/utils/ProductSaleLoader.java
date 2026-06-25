package utils;

import model.ProductSale;

import java.io.*;
import java.util.*;

public class ProductSaleLoader {

    public static List<ProductSale> loadSales() {

        List<ProductSale> list = new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "data/productsales.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                // data[0] = Product ID (ignored here)
                // data[1] = Product Name
                // data[2] = Units Sold

                list.add(
                        new ProductSale(
                                data[1],
                                Integer.parseInt(data[2])));
            }

            br.close();

        } catch (Exception e) {

            System.out.println(e);
        }

        return list;
    }
}