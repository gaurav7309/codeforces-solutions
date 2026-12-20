// Codeforces: https://codeforces.com/contest/266/A
// Problem: Stones on the Table
// Submission: https://codeforces.com/contest/266/submission/400436255
// Language: Java 21
// Submitted: 2026-11-30T16:52:36.000Z
// Rating: 800

import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        int ans = 0;
        for(int i = 0;i<n-1;i++){
            if(s.charAt(i)==s.charAt(i+1)){
                ans++;
            }

        }
       System.out.println(ans);
    }
}
