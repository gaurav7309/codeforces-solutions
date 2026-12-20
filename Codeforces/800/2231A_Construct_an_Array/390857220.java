// Codeforces: https://codeforces.com/contest/2231/A
// Problem: Construct an Array
// Submission: https://codeforces.com/contest/2231/submission/390857220
// Language: Java 21
// Submitted: 2026-09-15T18:04:23.000Z
// Rating: 800
import java.util.*;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            for (int i = 1; i <= n; i++) {
                System.out.print(2 * i - 1 + " ");
            }

            System.out.println();
        }
    }
}
