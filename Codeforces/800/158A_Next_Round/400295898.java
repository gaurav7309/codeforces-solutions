// Codeforces: https://codeforces.com/contest/158/A
// Problem: Next Round
// Submission: https://codeforces.com/contest/158/submission/400295898
// Language: Java 21
// Submitted: 2026-11-29T09:07:38.000Z
// Rating: 800

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        var a = new int[n];

        int ans = 0;
        for(int i= 0;i<n;i++){
            a[i] = sc.nextInt();

        }
        int check  = a[k-1];

        for(int i= 0;i<n;i++){
       if(a[i]>=check && a[i] !=0){
           ans++;
       }

        }

        System.out.println(ans);
    }
}
