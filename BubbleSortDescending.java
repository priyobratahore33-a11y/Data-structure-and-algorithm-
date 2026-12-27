import java.util.Scanner;

public class BubbleSortDescending {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[100];
        int n, temp;

        // Input the number of elements
        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        // Input array elements
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        // Bubble Sort in descending order
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (a[j] < a[j + 1]) {
                    // Swap adjacent elements
                    temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }

        // Display sorted array
        System.out.print("Descending Order: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}