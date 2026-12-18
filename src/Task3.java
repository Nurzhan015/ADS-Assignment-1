import java.util.Scanner;

public class Task3 {
    static int calls = 0;

    static long modPower(long a, int n, int m) {
        calls++;

        if (n == 0) {
            return 1 % m;
        }

        return (a % m * modPower(a, n - 1, m)) % m;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        int n = sc.nextInt();
        int m = sc.nextInt();

        if (a < 0 || n < 0 || m <= 0) {
            System.out.println("Invalid input");
            return;
        }

        System.out.println("Result: " + modPower(a, n, m));
        System.out.println("Calls: " + calls);
    }
}