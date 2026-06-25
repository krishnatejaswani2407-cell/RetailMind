package service;

import java.io.FileWriter;
import java.time.LocalDateTime;

public class ReportService {

    public void generateSystemReport() {

        try {

            FileWriter fw =
                    new FileWriter(
                            "data/reports.txt");

            fw.write(
                    "=====================================\n");

            fw.write(
                    "        RETAILMIND SYSTEM REPORT\n");

            fw.write(
                    "=====================================\n\n");

            fw.write(
                    "Generated On : "
                    + LocalDateTime.now()
                    + "\n\n");

            fw.write(
                    "PRODUCT MANAGEMENT\n");

            fw.write(
                    "- Products Added Successfully\n");

            fw.write(
                    "- Product Search Enabled\n");

            fw.write(
                    "- Product Deletion Enabled\n\n");

            fw.write(
                    "CUSTOMER MANAGEMENT\n");

            fw.write(
                    "- Customer Registration Active\n");

            fw.write(
                    "- Customer Records Maintained\n\n");

            fw.write(
                    "BILLING & REVENUE\n");

            fw.write(
                    "- Billing Queue Active\n");

            fw.write(
                    "- Revenue Tracking Enabled\n\n");

            fw.write(
                    "INVENTORY CONTROL\n");

            fw.write(
                    "- Stock Validation Enabled\n");

            fw.write(
                    "- Low Stock Detection Active\n\n");

            fw.write(
                    "SUPPLIER NETWORK\n");

            fw.write(
                    "- BFS Traversal Available\n");

            fw.write(
                    "- DFS Traversal Available\n");

            fw.write(
                    "- MST Optimization Available\n\n");

            fw.write(
                    "ROUTE OPTIMIZATION\n");

            fw.write(
                    "- Dijkstra Algorithm\n");

            fw.write(
                    "- Bellman Ford Algorithm\n");

            fw.write(
                    "- Floyd Warshall Algorithm\n");

            fw.write(
                    "- Topological Scheduling\n\n");

            fw.write(
                    "SALES ANALYTICS\n");

            fw.write(
                    "- Segment Tree Analysis\n");

            fw.write(
                    "- Fenwick Tree Analysis\n");

            fw.write(
                    "- Product Ranking Available\n\n");

            fw.write(
                    "BUSINESS OPTIMIZATION\n");

            fw.write(
                    "- Activity Selection\n");

            fw.write(
                    "- Fractional Knapsack\n");

            fw.write(
                    "- 0/1 Knapsack\n");

            fw.write(
                    "- Demand Prediction\n\n");

            fw.write(
                    "SYSTEM STATUS : ACTIVE\n");

            fw.write(
                    "=====================================\n");

            fw.close();

            System.out.println(
                    "\n===== SYSTEM REPORT =====");

            System.out.println(
                    "Report Saved Successfully");

            System.out.println(
                    "Location : data/reports.txt");

            System.out.println(
                    "=========================");

        }
        catch(Exception e) {

            System.out.println(e);
        }
    }
}