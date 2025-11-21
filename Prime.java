import java.util.Scanner;
public class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size = sc.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Prime number check:");
        for (int i = 0; i < size; i++) {
            int num = arr[i];
            int count = 0;
            if (num <= 1) {
                System.out.println(num + " is not a prime number.");
                continue;
            }
            for (int j = 2; j <= num / 2; j++) {
                if (num % j == 0) {
                    count++;
                }
            }
            if (count == 0) {
                System.out.println(num + " is a prime number.");
            } else {
                System.out.println(num + " is not a prime number.");
            }
        }
    }
}
