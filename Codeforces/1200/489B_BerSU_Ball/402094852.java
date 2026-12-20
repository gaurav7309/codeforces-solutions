// Codeforces: https://codeforces.com/contest/489/B
// Problem: BerSU Ball
// Submission: https://codeforces.com/contest/489/submission/402094852
// Language: Java 21
// Submitted: 2026-12-14T10:56:07.000Z
// Rating: 1200


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }


        int m = sc.nextInt();
        int[] b = new int[m];

        for (int i = 0; i < m; i++) {
             b[i] = sc.nextInt();
        }
        Arrays.sort(a);
        Arrays.sort(b);
        var list = new ArrayList<Integer>();
        // then convert the second girl array to the arraly list fo that if the girl is the book with the bots then it is removing from the list and the bots array we are traversing
       for(int i = 0;i<m;i++){
           list.add(b[i]);
       }
       int ans = 0;
       for(int i = 0;i<n;i++){
           for(int j = 0;j<list.size() && i<n;j++){
               if(Math.abs(a[i]-list.get(j))==1){
                   ans++;
                   list.remove(j);
                   j--;
                   i++;
               }

               else if(Math.abs(a[i]-list.get(j))==0){
                   ans++;
                   list.remove(j);
                   j--;
                   i++;
               }
           }
       }
        System.out.println(ans);
    }
}
