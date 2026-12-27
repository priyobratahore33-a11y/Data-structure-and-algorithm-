import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[100];
        int n, item, low, high, mid, found = 0;

        System.out.print("Enter the number of elements: ");
        n = sc.nextInt();

        if (n <= 0 || n > 100) {
            System.out.println("Invalid array size!");
            sc.close();
            return;
        }

        System.out.println("Enter " + n + " elements in ascending order:");
        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        System.out.print("Enter the element to search: ");
        item = sc.nextInt();

        low = 0;
        high = n - 1;

        // Perform binary search
        while (low <= high) {
            mid = (low + high) / 2;

            if (a[mid] == item) {
                System.out.println("Element found at position " + (mid + 1));
                found = 1;
                break;
            }
            else if (item < a[mid])
                high = mid - 1;
            else
                low = mid + 1;
        }

        if (found == 0)
            System.out.println("Element not found in the array.");

        sc.close();
    }
}