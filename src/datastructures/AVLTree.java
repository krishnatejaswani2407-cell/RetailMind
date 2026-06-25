package datastructures;

import model.Product;

public class AVLTree {

    private AVLNode root;

    int height(AVLNode node) {

        if(node == null)
            return 0;

        return node.height;
    }

    int getBalance(AVLNode node) {

        if(node == null)
            return 0;

        return height(node.left)
                - height(node.right);
    }

    AVLNode rightRotate(AVLNode y) {

        AVLNode x = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height =
                Math.max(height(y.left),
                        height(y.right)) + 1;

        x.height =
                Math.max(height(x.left),
                        height(x.right)) + 1;

        return x;
    }

    AVLNode leftRotate(AVLNode x) {

        AVLNode y = x.right;
        AVLNode t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height =
                Math.max(height(x.left),
                        height(x.right)) + 1;

        y.height =
                Math.max(height(y.left),
                        height(y.right)) + 1;

        return y;
    }

    public void insert(Product product) {

        root = insertNode(root, product);
    }

    private AVLNode insertNode(
            AVLNode node,
            Product product) {

        if(node == null)
            return new AVLNode(product);

        if(product.getProductId()
                < node.product.getProductId()) {

            node.left =
                    insertNode(node.left,
                            product);
        }
        else {

            node.right =
                    insertNode(node.right,
                            product);
        }

        node.height =
                1 + Math.max(
                        height(node.left),
                        height(node.right));

        int balance =
                getBalance(node);

        if(balance > 1 &&
                product.getProductId()
                        < node.left.product.getProductId())

            return rightRotate(node);

        if(balance < -1 &&
                product.getProductId()
                        > node.right.product.getProductId())

            return leftRotate(node);

        if(balance > 1 &&
                product.getProductId()
                        > node.left.product.getProductId()) {

            node.left =
                    leftRotate(node.left);

            return rightRotate(node);
        }

        if(balance < -1 &&
                product.getProductId()
                        < node.right.product.getProductId()) {

            node.right =
                    rightRotate(node.right);

            return leftRotate(node);
        }

        return node;
    }

    public void displayInventory() {

        inorder(root);
    }

    private void inorder(
            AVLNode node) {

        if(node != null) {

            inorder(node.left);

            System.out.println(
                    node.product);

            inorder(node.right);
        }
    }
    
    public Product search(int productId) {

        return searchNode(root, productId);
    }
    
    private Product searchNode(
            AVLNode node,
            int productId) {

        if(node == null)
            return null;

        if(node.product.getProductId()
                == productId)

            return node.product;

        if(productId
                < node.product.getProductId())

            return searchNode(
                    node.left,
                    productId);

        return searchNode(
                node.right,
                productId);
    }
}