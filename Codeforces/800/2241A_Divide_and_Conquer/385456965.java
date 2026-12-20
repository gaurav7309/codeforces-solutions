// Codeforces: https://codeforces.com/contest/2241/A
// Problem: Divide and Conquer
// Submission: https://codeforces.com/contest/2241/submission/385456965
// Language: Java 21
// Submitted: 2026-08-03T18:43:38.000Z
// Rating: 800

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int x = sc.nextInt();
            int y = sc.nextInt();
            if(x>=y && x%y==0){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }

    }

}
