import java.util.Scanner;

public class BubbleSort{

    public static void bubbleSort(int[] list) {
        int n = list.length;
        boolean swapped;

        do {
            swapped = false;

            for (int i = 1; i <= n - 1; i++) {
                if (list[i - 1] > list[i]) {
                    // Swap list[i-1] and list[i]
                    int temp = list[i - 1];
                    list[i - 1] = list[i];
                    list[i] = temp;

                    swapped = true;
                }
            }

            // Optimization: last element is in correct position
            n = n - 1;

        } while (swapped);
    }

    // Method to print the array
    public static void printArray(int[] list) {
        for (int num : list) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter size of the array: ");
        int n = input.nextInt();

        int[] list = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            list[i] = input.nextInt();
        }

        System.out.println("Original array:");
        printArray(list);// the original array before sorting 
 
        // first you call the method and pass the array to it,
        bubbleSort(list);// this where the sorting happens 

        System.out.println("Sorted array:");
        printArray(list);
    }
}