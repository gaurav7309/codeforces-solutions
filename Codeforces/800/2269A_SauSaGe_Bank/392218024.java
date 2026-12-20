// Codeforces: https://codeforces.com/contest/2269/A
// Problem: SauSaGe Bank
// Submission: https://codeforces.com/contest/2269/submission/392218024
// Language: Java 21
// Submitted: 2026-09-26T16:04:30.000Z
// Rating: 800
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            int ans = (int)Math.pow(2, n - k + 1) + 2 * (k - 1);

            System.out.println(ans);
        }
    }
}
