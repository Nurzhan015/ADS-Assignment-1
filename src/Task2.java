import java.util.Scanner;

public class Task2 {
    static int calls = 0;

    static int findMax(int[] arr, int n) {
        calls++;

        if (n == 1) {
            return arr[0];
        }

        int max = findMax(arr, n - 1);

        if (arr[n - 1] > max) {
            return arr[n - 1];
        }

        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            return;
        }

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Maximum: " + findMax(arr, n));
        System.out.println("Calls: " + calls);
    }
}