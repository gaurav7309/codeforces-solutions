// Codeforces: https://codeforces.com/contest/2218/B
// Problem: The 67th 6-7 Integer Problem
// Submission: https://codeforces.com/contest/2218/submission/389806653
// Language: Java 21
// Submitted: 2026-09-07T19:18:14.000Z
// Rating: 800

import java.util.*;
public class Main{
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int t = sc.nextInt();
       while (t-- > 0) {
           int[] a = new int[7];
           for (int i = 0; i < 7; i++) {
               a[i] = sc.nextInt();
           }

           // find the max out of the arr;

           int max = Integer.MIN_VALUE;
           int sum = 0;
           for (int i = 0; i < 7; i++) {
               max = Math.max(max, a[i]);
               sum += a[i];
           }
           sum = -sum;
           sum += 2 * max;
           System.out.println(sum);
       }
   }
}
