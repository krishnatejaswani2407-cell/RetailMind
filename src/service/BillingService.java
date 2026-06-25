package service;

import java.util.LinkedList;
import java.util.Queue;

import model.Bill;
import utils.FileHandler;

public class BillingService {

    Queue<Bill> billingQueue =
            new LinkedList<>();

    public void addBill(Bill bill) {

        billingQueue.add(bill);

        FileHandler.writeBillToFile(
                bill.toString());

        System.out.println(
                "Bill Added To Queue");
    }

    public void processBill() {

        if(billingQueue.isEmpty()) {

            System.out.println(
                    "No Bills Available");

            return;
        }

        Bill bill =
                billingQueue.poll();

        System.out.println(
                "\n===== BILL GENERATED =====");

        System.out.println(
                "Bill ID : "
                        + bill.getBillId());

        System.out.println(
                "Customer : "
                        + bill.getCustomerName());

        System.out.println(
                "Amount : ₹"
                        + bill.getAmount());

        System.out.println(
                "========================");
    }

    public void displayQueue() {

        System.out.println(
                "\nBilling Queue");

        for(Bill b : billingQueue) {

            System.out.println(b);
        }
    }
}