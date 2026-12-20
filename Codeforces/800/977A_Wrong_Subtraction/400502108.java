// Codeforces: https://codeforces.com/contest/977/A
// Problem: Wrong Subtraction
// Submission: https://codeforces.com/contest/977/submission/400502108
// Language: Java 21
// Submitted: 2026-12-01T10:11:19.000Z
// Rating: 800


import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int i = 1;
        while(i<=k){
            if(n%10==0){
                n/=10;
            }
            else{
                n-=1;
            }
            i++;
        }
       System.out.println(n);
    }
}
