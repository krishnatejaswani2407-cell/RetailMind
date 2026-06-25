package service;

import model.ProductSale;
import utils.ProductSaleLoader;

import java.util.*;

public class ProductRankingService {

    public void showRanking() {

        List<ProductSale> products =
                ProductSaleLoader.loadSales();

        products.sort(
                (a,b) ->
                        b.getSales()
                                - a.getSales());

        System.out.println(
                "\nTOP SELLING PRODUCTS");

        int rank = 1;

        for(ProductSale p :
                products) {

            System.out.println(
                    rank + ". "
                    + p.getProductName()
                    + " - "
                    + p.getSales());

            rank++;
        }
    }
}