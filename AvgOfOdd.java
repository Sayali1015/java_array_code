import java.util.Scanner;
public class AvgOfOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size the array");
        int size = sc.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter the Number :");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                sum = sum + arr[i];
                count++;
            }
        }
        double avg = (double) sum / count;
        System.out.println("the odd number of avg  " + avg);
    }
}
