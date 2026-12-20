// Codeforces: https://codeforces.com/contest/337/A
// Problem: Puzzles
// Submission: https://codeforces.com/contest/337/submission/402258660
// Language: Java 21
// Submitted: 2026-12-15T10:02:16.000Z
// Rating: 900


import java.util.Arrays;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] a = new int[m];

        for (int i = 0; i < m; i++) {
            a[i] = sc.nextInt();
        }
        Arrays.sort(a);
        int min = Integer.MAX_VALUE;
        // first we have to sort the ele after the sorting we have to checl each of the time a[i+n-1] -a[i] find the minimum  diffenerces between them this is how it shold be the work
        for (int i = 0; i < m && i+n-1<m; i++) {
           min = Math.min(min,a[i+n-1]-a[i]);
        }
        System.out.println(min);
    }

}
