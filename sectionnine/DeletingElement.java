
import java.util.Scanner;

public class DeletingElement {
    public static void main(String[] args) {
        int[] A = {5, 9, 6, 10, 12, 7, 3, 5, 4, 2};
        int n = A.length; // Size of array

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter index to delete (0 to " + (n - 1) + "): ");
        int index = sc.nextInt();
        sc.close();

        if (index < 0 || index >= n) {
            System.out.println("Invalid index!");
            return;
        }

        // Print original array
        System.out.print("Original Array: ");
        for (int x : A)
            System.out.print(x + " ");
        System.out.println();

        // Shift elements left to overwrite the deleted index
        for (int i = index; i < n - 1; i++) {
            A[i] = A[i + 1];
        }

        // Print array after deletion (last element is duplicated)
        System.out.print("Array after deletion: ");
        for (int i = 0; i < n - 1; i++) {
            System.out.print(A[i] + " ");
        }
        System.out.println();
    }
}
