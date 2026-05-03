import java.util.*;

// this program finds median of array

// median means middle value after sorting
public class MedianElement {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // input size
        System.out.println("Enter size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // input elements
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // sort array
        Arrays.sort(arr);

        // if size is odd then middle element is direct
// if size is even then i take average of two middle values
        if (n % 2 == 1) {
            // odd case
            System.out.println("Median: " + arr[n / 2]);
        } else {
            // even case
            int median = (arr[n / 2] + arr[n / 2 - 1]) / 2;
            System.out.println("Median: " + median);
        }
    }
}