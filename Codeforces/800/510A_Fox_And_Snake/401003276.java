// Codeforces: https://codeforces.com/contest/510/A
// Problem: Fox And Snake
// Submission: https://codeforces.com/contest/510/submission/401003276
// Language: Java 21
// Submitted: 2026-12-05T16:18:38.000Z
// Rating: 800


import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int m  =sc.nextInt();
       int c = 0;
       int check =  0;
       int even = 0;
       for(int i = 0;i<n;i+=2){
           for(int j = 0;j<m;j++){
               System.out.print("#");
           }
           c++;
           System.out.println();
           if(even%2==0){
           // for the pritinf the hashtag to the string
           if(c<n){
           for(int j = 0;j<m-1;j++){
               System.out.print(".");
           }
           System.out.println("#");
           c++;
       }}
           else if(c<n){
               System.out.print("#");
               for(int j = 0;j<m-1;j++){
                   System.out.print(".");
               }
               System.out.println();
               c++;
           }
           even++;
       }
    }
}
