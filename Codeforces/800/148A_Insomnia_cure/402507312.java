// Codeforces: https://codeforces.com/contest/148/A
// Problem: Insomnia cure
// Submission: https://codeforces.com/contest/148/submission/402507312
// Language: Java 21
// Submitted: 2026-12-16T18:58:32.000Z
// Rating: 800


import java.util.Scanner;

public class Main{
     public static void main(String[] args) {
             Scanner sc = new Scanner(System.in);


             int k = sc.nextInt();
             int l = sc.nextInt();
             int m = sc.nextInt();
             int n = sc.nextInt();
             int d = sc.nextInt();
             int ans = 0;
             for(int i = 1;i<=d;i++){
                 if(i%k==0 || i%l==0 ||i%m==0 ||i%n==0 ){
                     ans++;
                 }
             }
             
         System.out.println(ans);
             sc.close();
         }
}
