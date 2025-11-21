import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size the array");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the Elements");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();

        }
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            int fact = 1;
            for (int j = 1; j <= arr[i]; j++) {
                fact = fact * j;
            }

            sum = sum + fact;

        }
        System.out.println("the factorial :" + sum);

    }
}