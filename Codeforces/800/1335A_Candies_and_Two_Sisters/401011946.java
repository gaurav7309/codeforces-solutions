// Codeforces: https://codeforces.com/contest/1335/A
// Problem: Candies and Two Sisters
// Submission: https://codeforces.com/contest/1335/submission/401011946
// Language: Java 21
// Submitted: 2026-12-05T17:10:34.000Z
// Rating: 800


import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0) {
            int n = sc.nextInt();
//            int temp = n - 1;
//            int memp = 1;
           int ans = 0;
//            while (temp>memp){
//                temp--;
//                memp++;
//                ans++;
//            }
            if(n%2==0){
                ans = n/2-1;
            }
            else{
                ans = n/2;
            }
            System.out.println(ans);
        }
    }
}
