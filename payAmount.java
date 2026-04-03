// Question 1: Discount Calculator Program
// Write a program to calculate the final payable amount after applying a discount based on the total purchase amount entered by the user.

import java.util.Scanner;

public class payAmount {
    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);

        System.out.print("Enter total purchase amount (₹): ");
        double amount = sc.nextDouble();

        
        if (amount < 0) {
            System.out.println("Error: Invalid Amount");
        } else {
            double discount = 0;

            if (amount < 1000) {
                discount = 0.05 * amount;
            } else if (amount <= 5000) {
                discount = 0.10 * amount;
            } else {
                discount = 0.15 * amount;
            }

            double finalAmount = amount - discount;

            System.out.println("Final Payable Amount: " + finalAmount);
        }
    }
}
