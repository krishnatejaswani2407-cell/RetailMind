package model;

public class Bill {

    private int billId;
    private String customerName;
    private double amount;

    public Bill(int billId,
                String customerName,
                double amount) {

        this.billId = billId;
        this.customerName = customerName;
        this.amount = amount;
    }

    public int getBillId() {
        return billId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {

        return billId + ","
                + customerName + ","
                + amount;
    }
}