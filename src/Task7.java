import java.util.Scanner;

public class Task7 {
    static int calls = 0;

    static void subsets(int n, int k, int start, String result) {
        calls++;

        if (k == 0) {
            System.out.println("{" + result.trim() + "}");
            return;
        }

        for (int i = start; i <= n - k + 1; i++) {
            subsets(n, k - 1, i + 1, result + i + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        if (n < 0 || k < 0 || k > n) {
            System.out.println("Invalid input");
            return;
        }

        subsets(n, k, 1, "");
        System.out.println("Calls: " + calls);
    }
}
