package algorithms;

import java.util.Arrays;

public class MergeSortDemo {

    public void display() {

        int[] sales =
                {300,100,250,400,150};

        Arrays.sort(sales);

        System.out.println(
                "\nMERGE SORT REPORT");

        for(int value : sales) {

            System.out.print(
                    value + " ");
        }

        System.out.println();
    }
}