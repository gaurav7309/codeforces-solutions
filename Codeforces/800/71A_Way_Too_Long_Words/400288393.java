// Codeforces: https://codeforces.com/contest/71/A
// Problem: Way Too Long Words
// Submission: https://codeforces.com/contest/71/submission/400288393
// Language: Java 21
// Submitted: 2026-11-29T07:42:46.000Z
// Rating: 800


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n-->0) {
            String s = sc.next();
            int len  = s.length();
            String result  = "";
            boolean flag = true;
             if(len>10){
                result+=s.charAt(0);
                result+=Integer.toString(len-2);
                result+=s.charAt(len-1);
                flag = false;
             }
             if(flag){
                 System.out.println(s);
             }
             else{
                 System.out.println(result);
             }
        }
    }
}
