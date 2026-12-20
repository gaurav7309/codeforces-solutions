// Codeforces: https://codeforces.com/contest/405/A
// Problem: Gravity Flip
// Submission: https://codeforces.com/contest/405/submission/384788973
// Language: Java 21
// Submitted: 2026-07-29T17:06:40.000Z
// Rating: 900

import java.util.*;
public class Main {
   public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
        arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        for(int i = 0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }

    }

