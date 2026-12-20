// Codeforces: https://codeforces.com/contest/339/A
// Problem: Helpful Maths
// Submission: https://codeforces.com/contest/339/submission/400415120
// Language: Java 21
// Submitted: 2026-11-30T13:19:52.000Z
// Rating: 800


import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int n = s.length();

            int [] arr  = new int[n-n/2];
       int id = 0;
       for(int i = 0;i<n;i++){
           if(s.charAt(i)>='0' && s.charAt(i)<='9') {
               arr[id++] = s.charAt(i)-'0';
           }
       }
        Arrays.sort(arr);
        StringBuilder  ans = new StringBuilder();
        for(int   i = 0;i<arr.length;i++){
          ans.append(arr[i]);

          ans.append('+');
        }
        ans.deleteCharAt(ans.length()-1);
        System.out.println(ans.toString());
    }
}
