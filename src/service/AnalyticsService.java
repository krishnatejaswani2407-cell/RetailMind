package service;

import java.util.Map;

import utils.SalesLoader;

public class AnalyticsService {

    public void salesAnalytics() {

        Map<String,Integer> sales =
                SalesLoader.loadSales();

        int total = 0;

        String bestMonth = "";

        int max = 0;

        for(String month :
                sales.keySet()) {

            int revenue =
                    sales.get(month);

            total += revenue;

            if(revenue > max) {

                max = revenue;

                bestMonth = month;
            }
        }

        System.out.println(
                "\nSALES ANALYTICS");

        System.out.println(
                "Total Revenue : "
                        + total);

        System.out.println(
                "Best Month : "
                        + bestMonth);

        System.out.println(
                "Average Revenue : "
                        + (total /
                                sales.size()));
    }
}