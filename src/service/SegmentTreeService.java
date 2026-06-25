package service;

import java.util.Map;

import datastructures.SegmentTree;
import utils.SalesLoader;

public class SegmentTreeService {

    public void revenueQuery() {

        Map<String,Integer> sales =
                SalesLoader.loadSales();

        int[] revenue =
                new int[sales.size()];

        int index = 0;

        for(Integer value :
                sales.values()) {

            revenue[index++] =
                    value;
        }

        SegmentTree st =
                new SegmentTree(
                        revenue);

        int janToMar =
                st.query(0,2);

        System.out.println(
                "\nSEGMENT TREE");

        System.out.println(
                "Revenue Jan-Mar : "
                        + janToMar);

        int febToApr =
                st.query(1,3);

        System.out.println(
                "Revenue Feb-Apr : "
                        + febToApr);
    }
}