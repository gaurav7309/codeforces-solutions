// Codeforces: https://codeforces.com/contest/2252/A
// Problem: Boss Fight
// Submission: https://codeforces.com/contest/2252/submission/389219360
// Language: Java 21
// Submitted: 2026-09-02T18:32:36.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int temp = 0;
            int sum = 0;
            int te = 0;

            if (n == 1) {
                System.out.println(a[0]);
                te = 1;
            }

            if (te == 0) {
                int max = 0;
                int value = 0;

                // Find the maximum frequency
                for (int i = 0; i < n; i++) {
                    temp = 0;

                    for (int j = 0; j < n; j++) {
                        if (a[i] == a[j]) {
                            temp++;
                        }
                    }

                    if (temp > max) {
                        max = temp;
                        value = a[i];
                    }
                }

                // Total sum
                for (int i = 0; i < n; i++) {
                    sum += a[i];
                }

                // If one value occurs too many times
                int extra = max - ((n - max) + 2);

                if (extra > 0) {
                    sum -= extra * value;
                }

                System.out.println(sum);
            }
        }
    }
}
