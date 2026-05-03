import java.util.*;

// i am checking if two strings are anagram or not
// anagram means both words have same letters but different order

public class AnagramChecker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // taking input from user
        System.out.println("Enter first string:");
        String str1 = sc.nextLine();

        System.out.println("Enter second string:");
        String str2 = sc.nextLine();

        // first i convert string into char array
// because sorting works on array
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        // sorting both arrays if both become same after sorting then they are anagram
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Arrays.equals is used to compare both arrays
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("YES"); // anagram
        } else {
            System.out.println("NO");
        }
    }
}