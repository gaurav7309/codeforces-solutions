// Codeforces: https://codeforces.com/contest/231/A
// Problem: Team
// Submission: https://codeforces.com/contest/231/submission/400290084
// Language: Java 21
// Submitted: 2026-11-29T08:02:33.000Z
// Rating: 800

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = 0;
        while(n-->0){
            int petya = sc.nextInt();
            int Vasya  = sc.nextInt();
            int tanya  = sc.nextInt();

            if(petya==1 && Vasya== 1 || petya==1 && tanya == 1 ||  Vasya == 1 && tanya == 1 ){
             ans++;
            }
        }
        System.out.println(ans);
    }
}
