// Codeforces: https://codeforces.com/contest/677/A
// Problem: Vanya and Fence
// Submission: https://codeforces.com/contest/677/submission/400507195
// Language: Java 21
// Submitted: 2026-12-01T11:06:04.000Z
// Rating: 800


import java.util.Scanner;

public class Main{
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int k = sc.nextInt();
       int [] a = new int[n];
       int ans = 0;
       for(int i = 0;i<n;i++){
           a[i] = sc.nextInt();
           if(a[i]>k){
               ans+=2;
           }
           else{
               ans+=1;
           }
       }
       System.out.println(ans);
    }
}
