// Codeforces: https://codeforces.com/contest/96/A
// Problem: Football
// Submission: https://codeforces.com/contest/96/submission/384793800
// Language: Java 21
// Submitted: 2026-07-29T17:48:04.000Z
// Rating: 900
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        int count = 1;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
                if (count >= 7) {
                    System.out.println("YES");
                    return;
                }
            } else {
                count = 1;
            }
        }

        System.out.println("NO");
    }
}
