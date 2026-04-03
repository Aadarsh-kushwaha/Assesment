import java.util.*;

public class BalloonCapacity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int n = sc.nextInt();

        int[] W = new int[n];

        System.out.println("Enter weights:");
        for (int i = 0; i < n; i++) {
            W[i] = sc.nextInt();
        }

        System.out.print("Enter maximum capacity: ");
        int Y = sc.nextInt();

        // Sort weights (Greedy step)
        Arrays.sort(W);

        int count = 0;
        int totalWeight = 0;

        for (int i = 0; i < n; i++) {
            if (totalWeight + W[i] <= Y) {
                totalWeight += W[i];
                count++;
            } else {
                break;
            }
        }

        System.out.println("Maximum People: " + count);

        
    }
}