package algorithms;

import java.util.Arrays;

public class QuickSortDemo {

    public void rankProducts() {

        String[] products = {

                "Laptop",
                "Mouse",
                "Keyboard",
                "Monitor"
        };

        Arrays.sort(products);

        System.out.println(
                "\nPRODUCT RANKING");

        for(String p : products) {

            System.out.println(p);
        }
    }
}