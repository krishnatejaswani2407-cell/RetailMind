package service;

import java.io.FileWriter;
import java.util.List;

import datastructures.AVLTree;
import model.Product;
import utils.FileHandler;
import utils.ProductFileManager;
import utils.ProductLoader;

public class InventoryService {

    AVLTree inventory =
            new AVLTree();

    public void addProduct(
            Product product) {

        Product existing =
                inventory.search(
                        product.getProductId());

        if(existing != null) {

            System.out.println(
                    "Product ID Already Exists");

            return;
        }

        inventory.insert(product);

        String data =
                product.getProductId() + ","
                + product.getProductName() + ","
                + product.getPrice() + ","
                + product.getQuantity();

        FileHandler.writeToFile(data);

        System.out.println(
                "Product Added Successfully");
    }

    public void displayProducts() {

        System.out.println(
                "\nPRODUCT INVENTORY");

        inventory.displayInventory();
    }

    public void deleteProduct(
            int productId) {

        List<Product> products =
                ProductFileManager.getProducts();

        boolean removed =
                products.removeIf(
                        p -> p.getProductId()
                                == productId);

        if(removed) {

            saveAllProducts(products);

            inventory =
                    new AVLTree();

            loadInventory();

            System.out.println(
                    "Product Deleted Successfully");
        }
        else {

            System.out.println(
                    "Product Not Found");
        }
    }

    public void checkLowStock() {

        List<Product> products =
                ProductFileManager.getProducts();

        System.out.println(
                "\nLOW STOCK PRODUCTS");

        boolean found = false;

        for(Product p : products) {

            if(p.getQuantity() < 5) {

                found = true;

                System.out.println(
                        p.getProductId()
                        + " | "
                        + p.getProductName()
                        + " | Remaining : "
                        + p.getQuantity());
            }
        }

        if(!found) {

            System.out.println(
                    "No Low Stock Products");
        }
    }

    public void searchProduct(
            int productId) {

        Product p =
                inventory.search(productId);

        if(p != null) {

            System.out.println(
                    "\nPRODUCT FOUND");

            System.out.println(p);
        }
        else {

            System.out.println(
                    "Product Not Found");
        }
    }

    public void loadInventory() {

        List<Product> products =
                ProductLoader.loadProducts();

        for(Product p : products) {

            inventory.insert(p);
        }
    }

    public Product getProductById(
            int productId) {

        return inventory.search(
                productId);
    }

    public boolean reduceStock(
            int productId,
            int quantity) {

        List<Product> products =
                ProductFileManager.getProducts();

        for(Product p : products) {

            if(p.getProductId()
                    == productId) {

                if(quantity >
                        p.getQuantity()) {

                    return false;
                }

                p.setQuantity(
                        p.getQuantity()
                                - quantity);

                saveAllProducts(
                        products);

                inventory =
                        new AVLTree();

                loadInventory();

                return true;
            }
        }

        return false;
    }

    private void saveAllProducts(
            List<Product> products) {

        try {

            FileWriter fw =
                    new FileWriter(
                            "data/products.txt");

            for(Product p : products) {

                fw.write(
                        p.getProductId()
                        + ","
                        + p.getProductName()
                        + ","
                        + p.getPrice()
                        + ","
                        + p.getQuantity()
                        + "\n");
            }

            fw.close();

        }
        catch(Exception e) {

            System.out.println(e);
        }
    }
}