
import java.util.Scanner;

public class MergeSortDescending {

    // Merge two parts in descending order
    static void merge(int a[], int low, int mid, int high) {
        int temp[] = new int[high - low + 1];
        int i = low, j = mid + 1, k = 0;

        while (i <= mid && j <= high) {
            if (a[i] >= a[j])
                temp[k++] = a[i++];
            else
                temp[k++] = a[j++];
        }

        while (i <= mid)
            temp[k++] = a[i++];

        while (j <= high)
            temp[k++] = a[j++];

        for (i = low, k = 0; i <= high; i++, k++)
            a[i] = temp[k];
    }

    // Divide and sort recursively
    static void mergeSort(int a[], int low, int high) {
        if (low < high) {
            int mid = (low + high) / 2;

            mergeSort(a, low, mid);
            mergeSort(a, mid + 1, high);
            merge(a, low, mid, high);
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int a[] = new int[100];

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        // Sort in descending order
        mergeSort(a, 0, n - 1);

        System.out.print("Descending Order: ");
        for (int i = 0; i < n; i++)
            System.out.print(a[i] + " ");

        sc.close();
    }
}
