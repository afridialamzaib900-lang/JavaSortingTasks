import java.util.*;

//in this program finds kth smallest element in array
public class KthSmallest {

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

        // input take from the user  k
        System.out.println("Enter k:");
        int k = sc.nextInt();

        // after sorting smallest elements come in beginning
// so kth smallest element is at index k-1
        Arrays.sort(arr);

        // printing result
        System.out.println("Answer: " + arr[k - 1]);
    }
}