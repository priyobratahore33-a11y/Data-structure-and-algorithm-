import java.util.Scanner;

public class ArrayTraversal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[100];
        int n;

        // Input array size
        System.out.print("Enter array size: ");
        n = sc.nextInt();

        // Input array elements
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        // Traverse the array
        System.out.println("Array elements are:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}