// Codeforces: https://codeforces.com/contest/1030/A
// Problem: In Search of an Easy Problem
// Submission: https://codeforces.com/contest/1030/submission/400650865
// Language: Java 21
// Submitted: 2026-12-02T16:39:27.000Z
// Rating: 800


import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] a = new int [n];
        for(int i = 0;i<n;i++){
            a[i] = sc.nextInt();

        }
        boolean flag = true;
        for(int i = 0;i<n;i++){
            if(a[i] == 1){
                System.out.println("HARD");
                 flag = false;
                break;
            }
        }
        if(flag){
            System.out.println("EASY");
        }



    }
}
