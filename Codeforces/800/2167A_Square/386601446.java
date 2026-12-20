// Codeforces: https://codeforces.com/contest/2167/A
// Problem: Square?
// Submission: https://codeforces.com/contest/2167/submission/386601446
// Language: Java 21
// Submitted: 2026-08-11T11:15:01.000Z
// Rating: 800

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int d = sc.nextInt();

            if (a != b || b != c || c != d) {
                System.out.println("NO");
            } else {
                System.out.println("YES");
            }
        }

        sc.close();
    }
}
