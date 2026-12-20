// Codeforces: https://codeforces.com/contest/734/A
// Problem: Anton and Danik
// Submission: https://codeforces.com/contest/734/submission/400505239
// Language: Java 21
// Submitted: 2026-12-01T10:45:00.000Z
// Rating: 800

import java.util.Scanner;

public class Main{
   public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        String s  = sc.next();
        int d = 0;
        int a = 0;
        for(int i = 0;i<n;i++){
            if(s.charAt(i)=='D'){
                d++;
            }
            else {
                a++;
            }
        }
        if(d>a){
            System.out.println("Danik"
            );
        }
        else if(d<a){
            System.out.println("Anton");
        }
        else{
            System.out.println("Friendship");
        }
    }
}
