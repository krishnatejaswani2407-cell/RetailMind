package datastructures;

import model.Product;

public class AVLNode {

    Product product;

    AVLNode left;
    AVLNode right;

    int height;

    public AVLNode(Product product) {

        this.product = product;
        height = 1;
    }
}