// Codeforces: https://codeforces.com/contest/1996/A
// Problem: Legs
// Submission: https://codeforces.com/contest/1996/submission/386638930
// Language: Java 21
// Submitted: 2026-08-11T15:50:14.000Z
// Rating: 800

import java.util.*;

public class leg {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t--> 0) {
            int n = sc.nextInt();
            int c = 0;
            while (n != 0) {
                if (n >= 4) {
                    n =n - 4;
                    c++;
                }
                else if (n == 2) {
                    n = n-2;
                    c++;
                }
            }

            System.out.println(c);
        }

    }
}
