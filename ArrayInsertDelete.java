import java.util.Scanner;

public class ArrayInsertDelete {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[100];
        int n, pos, value, choice;

        System.out.print("Enter array size: ");
        n = sc.nextInt();

        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        System.out.println("\n1. Insert\n2. Delete");
        System.out.print("Enter choice: ");
        choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter position and value: ");
            pos = sc.nextInt();
            value = sc.nextInt();

            // Shift elements to the right
            for (int i = n; i >= pos; i--)
                a[i] = a[i - 1];

            a[pos - 1] = value;
            n++;
        }
        else if (choice == 2) {
            System.out.print("Enter position to delete: ");
            pos = sc.nextInt();

            // Shift elements to the left
            for (int i = pos - 1; i < n - 1; i++)
                a[i] = a[i + 1];

            n--;
        }
        else {
            System.out.println("Invalid choice!");
            sc.close();
            return;
        }

        System.out.print("Updated array: ");
        for (int i = 0; i < n; i++)
            System.out.print(a[i] + " ");

        sc.close();
    }
}