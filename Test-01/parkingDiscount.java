import java.util.Scanner;

// Question 2: Parking Charges Calculator
// Write a program to calculate the total parking charge based on the number of hours a vehicle is parked.



public class parkingDiscount {
    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);

        System.out.print("Enter parking hours: ");
        int hours = sc.nextInt();

        if (hours < 0) {
            System.out.println("Error: Invalid Hours");
            return;
        }

        int total = 0;

        if (hours <= 2) {
            total = hours * 100;
        } 
        else if (hours <= 5) {
            total = (2 * 100) + (hours - 2) * 50;
        } 
        else {
            total = (2 * 100) + (3 * 50) + (hours - 5) * 20;
        }

        System.out.println("Total Parking Charge:" + total);

    }
}
