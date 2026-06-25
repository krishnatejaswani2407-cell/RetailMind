package service;

public class BillingReportService {

    private double totalRevenue = 0;

    public void addRevenue(
            double amount) {

        totalRevenue += amount;
    }

    public void generateReport() {

        System.out.println(
                "\n===== BILLING REPORT =====");

        System.out.println(
                "Total Revenue = ₹"
                        + totalRevenue);

        System.out.println(
                "=========================");
    }
}