// Codeforces: https://codeforces.com/contest/1856/B
// Problem: Good Arrays
// Submission: https://codeforces.com/contest/1856/submission/386710279
// Language: Java 21
// Submitted: 2026-08-12T06:51:08.000Z
// Rating: 900
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            long sum = 0;
            int cnt1 = 0;

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();

                sum += x;

                if (x == 1) {
                    cnt1++;
                }
            }

            if (n > 1 && sum >= cnt1 + n) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
