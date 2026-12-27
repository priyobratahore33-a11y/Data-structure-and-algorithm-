import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[100];
        int n, item, max, min, found = 0;

        // Input array size
        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        // Input array elements
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        // Initialize maximum and minimum
        max = min = a[0];

        // Find maximum and minimum
        for (int i = 1; i < n; i++) {
            if (a[i] > max)
                max = a[i];

            if (a[i] < min)
                min = a[i];
        }

        // Input search item
        System.out.print("Enter item to search: ");
        item = sc.nextInt();

        // Perform linear search
        for (int i = 0; i < n; i++) {
            if (a[i] == item) {
                System.out.println("Item found at position: " + (i + 1));
                found = 1;
                break;
            }
        }

        // Display search result
        if (found == 0)
            System.out.println("Item not found.");

        // Display maximum and minimum
        System.out.println("Maximum element: " + max);
        System.out.println("Minimum element: " + min);

        sc.close();
    }
}