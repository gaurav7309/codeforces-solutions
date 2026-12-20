// Codeforces: https://codeforces.com/contest/479/A
// Problem: Expression
// Submission: https://codeforces.com/contest/479/submission/402263588
// Language: Java 21
// Submitted: 2026-12-15T10:41:18.000Z
// Rating: 1000


import java.util.Arrays;
import java.util.Scanner;

public class Main {
     public static void main(String[] args) {
             Scanner sc = new Scanner(System.in);


             int a = sc.nextInt();
             int b = sc.nextInt();
             int c = sc.nextInt();
             // sort all the ele
             int [] arr  = new int[3];
             arr[0] = a;
             arr[1] = b;
             arr[2] = c;
//         Arrays.sort(arr);
         // to do all the thing that are the happens over the all the operation all these thing
         int first  = arr[0]+arr[1]*arr[2];
         int second  = arr[0]*(arr[1]+arr[2]);
         int third  = arr[0]*arr[1]*arr[2];
         int fourth  = (arr[0]+arr[1])*arr[2];
         int five =  arr[0]+arr[1]+arr[2];
         int max  = Math.max(first,Math.max(second,Math.max(third,Math.max(five,fourth))));
         System.out.println(max);
             sc.close();
         }
}
