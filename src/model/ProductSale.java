package model;

public class ProductSale {

    private String productName;
    private int sales;

    public ProductSale(
            String productName,
            int sales) {

        this.productName = productName;
        this.sales = sales;
    }

    public String getProductName() {
        return productName;
    }

    public int getSales() {
        return sales;
    }
}