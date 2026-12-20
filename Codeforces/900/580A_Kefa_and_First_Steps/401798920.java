// Codeforces: https://codeforces.com/contest/580/A
// Problem: Kefa and First Steps
// Submission: https://codeforces.com/contest/580/submission/401798920
// Language: Java 21
// Submitted: 2026-12-11T19:16:36.000Z
// Rating: 900

import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        int[] a = new int[t];

        for (int i = 0; i < t; i++) {
            a[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        int last = 0;
        int i = 1;

        // then find out the max lenth of the conqective for this i see that the if teh ele are the conquetive are the mae the a variale increase incease by the run if the  ele are the less than the secone ele  the we resent the variavle by the 0 and every time we have to mention athe mas tis is the logic begind it
        for(i = 1;i<t;i++){
            if(a[i-1]<=a[i]){
                continue;
            }
            else{

                max = Math.max(max,i-last);
                last = i;
            }
        }
        max = Math.max(max,i-last);
        if(max==Integer.MIN_VALUE){
            System.out.println(t);
        }
        else {
            System.out.println(max);
        }
    }
}
