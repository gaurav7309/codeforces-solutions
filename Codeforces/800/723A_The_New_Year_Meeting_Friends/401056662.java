// Codeforces: https://codeforces.com/contest/723/A
// Problem: The New Year: Meeting Friends
// Submission: https://codeforces.com/contest/723/submission/401056662
// Language: Java 21
// Submitted: 2026-12-06T06:04:31.000Z
// Rating: 800

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x1 = sc.nextInt();
        int x2 = sc.nextInt();
        int x3 = sc.nextInt();
        int [] a =new int[3];
        a[0] = x1;
        a[1] =x2;
        a[2] = x3;
        Arrays.sort(a);
        int ans = 0;
        ans+=Math.abs(a[1]-a[0]);
        ans+=Math.abs(a[1]-a[2]);
        System.out.println(ans);
    }

}
