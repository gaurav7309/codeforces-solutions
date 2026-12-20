// Codeforces: https://codeforces.com/contest/2218/A
// Problem: The 67th Integer Problem
// Submission: https://codeforces.com/contest/2218/submission/385015403
// Language: Java 21
// Submitted: 2026-07-31T17:18:25.000Z
// Rating: 800
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int x = sc.nextInt();

            if (x < 67) {
                System.out.println(x + 1);
            } else {
                System.out.println(67);
            }
        }
    }
}
