package service;

import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;

import model.Customer;

public class CustomerService {

    private ArrayList<Customer> customers =
            new ArrayList<>();

    public CustomerService() {

        loadCustomers();
    }

    public void addCustomer(
            Customer customer) {

        customers.add(customer);

        try {

            FileWriter fw =
                    new FileWriter(
                            "data/customers.txt",
                            true);

            fw.write(
                    customer.getCustomerId()
                    + ","
                    + customer.getCustomerName()
                    + "\n");

            fw.close();

        }
        catch(Exception e) {

            System.out.println(e);
        }

        System.out.println(
                "Customer Added Successfully");
    }

    public void displayCustomers() {

        System.out.println(
                "\nCUSTOMER LIST");

        for(Customer c : customers) {

            System.out.println(
                    c.getCustomerId()
                    + " | "
                    + c.getCustomerName());
        }
    }

    private void loadCustomers() {

        try {

            File file =
                    new File(
                            "data/customers.txt");

            if(!file.exists())
                return;

            Scanner sc =
                    new Scanner(file);

            while(sc.hasNextLine()) {

                String line =
                        sc.nextLine();

                String[] data =
                        line.split(",");

                customers.add(
                        new Customer(
                                Integer.parseInt(data[0]),
                                data[1]));
            }

            sc.close();
        }
        catch(Exception e) {

            System.out.println(e);
        }
    }
}