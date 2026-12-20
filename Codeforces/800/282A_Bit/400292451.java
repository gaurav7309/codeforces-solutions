// Codeforces: https://codeforces.com/contest/282/A
// Problem: Bit++
// Submission: https://codeforces.com/contest/282/submission/400292451
// Language: Java 21
// Submitted: 2026-11-29T08:31:03.000Z
// Rating: 800

import java.util.Scanner;
public class Main {
    // 2
    //X++
//--X
    public static void main(String[] args){
        Scanner sc  =  new Scanner(System.in);
        int n = sc.nextInt();
        int x1  = 0;
        while(n-->0){
            String s = sc.next();
            if(s.equals("X++") || s.equals("++X") ){
               x1 =  x1+1;
            }
            else if(s.equals("--X") || s.equals("X--") ){
                x1 = x1-1;
            }
        }
        System.out.println(x1);
    }
}
