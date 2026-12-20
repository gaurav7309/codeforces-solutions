// Codeforces: https://codeforces.com/contest/116/A
// Problem: Tram
// Submission: https://codeforces.com/contest/116/submission/400649622
// Language: Java 21
// Submitted: 2026-12-02T16:26:36.000Z
// Rating: 800

import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
       int n = sc.nextInt();
       int ans = Integer.MIN_VALUE;
       int use = 0;
       while(n-->0){
           int a = sc.nextInt();
           int b = sc.nextInt();
           use  = use - a+b;
           ans = Math.max(use,ans);
       }
       System.out.println(ans);
    }
}
