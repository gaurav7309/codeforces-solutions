// Codeforces: https://codeforces.com/contest/996/A
// Problem: Hit the Lottery
// Submission: https://codeforces.com/contest/996/submission/401828388
// Language: Java 21
// Submitted: 2026-12-12T05:56:31.000Z
// Rating: 800


import javax.swing.*;
import java.util.Scanner;

public class Main{
   public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);

//           System.out.print("Enter the ele: ");
           int n = sc.nextInt();
           // convert the numver to the arrat
       // conver the numver to the string so theat eailty find out the lee
       String s = Integer.toString(n);
       int len = s.length();
       // one more arrat intoduce for the ele
       char [] ai = s.toCharArray();
       int [] arr = new int[len];
//
       for(int i = 0;i<ai.length;i++){
           arr[i]  =(ai[i]-'0')*(int)Math.pow(10,len-i-1);
       }
       int ans = 0;
       // in the last perforn the ope each of teh ele that comes that elel diviede to tht eappropiate ele then the dibison that comes  stoer in the ans each f the times ans++ this hoq to solw this question
       for(int i = 0;i<arr.length;i++) {
           while (arr[i] > 0) {
               if (arr[i] >= 100) {

                   ans += arr[i] / 100;
                   arr[i] = arr[i] % 100;
               } else if (arr[i] >= 20) {
                   ans += arr[i] / 20;
                   arr[i] = arr[i] % 20;
               } else if (arr[i] >= 10) {
                   ans += arr[i] / 10;
                   arr[i] = arr[i] % 10;
               } else if (arr[i] >= 5) {
                   ans += arr[i] / 5;
                   arr[i] = arr[i] % 5;
               } else if (arr[i] >= 1) {
                   ans += arr[i] / 1;
                   arr[i] = arr[i] % 1;
               }
           }
       }
       System.out.println(ans);
           sc.close();

       }
}
