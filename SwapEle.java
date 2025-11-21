import java.util.Scanner;

class SwapEle {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Input array size
        System.out.print("Enter the size of the array: ");
        int size = scan.nextInt();

        int[] arr = new int[size];

        // Input array elements
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = scan.nextInt();
        }

        int mid = size / 2;

        if (size % 2 == 0) {
            // Even size: swap first half with second half
            for (int i = 0; i < mid; i++) {
                int temp = arr[i];
                arr[i] = arr[i + mid];
                arr[i + mid] = temp;
            }
        } else {
            // Odd size: leave the middle element, swap others
            for (int i = 0; i < mid; i++) {
                int temp = arr[i];
                arr[i] = arr[i + mid + 1];
                arr[i + mid + 1] = temp;
            }
        }

        // Output the result
        System.out.println("Array after swapping:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
