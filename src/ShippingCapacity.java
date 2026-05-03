import java.util.*;

// this problem is solved using binary search
// i used binary search because brute force is slow

public class ShippingCapacity {

    // function to check if possible
    public static boolean canShip(int[] weights, int days, int capacity) {

        int currentWeight = 0;
        int neededDays = 1;

        for (int w : weights) {

            // if exceed capacity start new day
            if (currentWeight + w > capacity) {
                neededDays++;
                currentWeight = 0;
            }

            currentWeight += w;
        }

        return neededDays <= days;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input size
        System.out.println("Enter size:");
        int n = sc.nextInt();

        int[] weights = new int[n];

        // left is max weight because capacity cannot be smaller than max weight
// right is sum of all weights (maximum possible capacity)
        System.out.println("Enter weights:");
        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();
        }

        // input days
        System.out.println("Enter days:");
        int days = sc.nextInt();

        int left = 0;
        int right = 0;

        // find range
        for (int w : weights) {
            left = Math.max(left, w); // minimum
            right += w;               // maximum
        }

        int answer = right;

        // binary search // if capacity is enough then try smaller capacity
        //else increase capacity
        while (left <= right) {
            int mid = (left + right) / 2;

            if (canShip(weights, days, mid)) {
                answer = mid;
                right = mid - 1; // try smaller
            } else {
                left = mid + 1;
            }
        }

        System.out.println("Minimum capacity: " + answer);
    }
}