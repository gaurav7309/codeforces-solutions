// Codeforces: https://codeforces.com/contest/263/A
// Problem: Beautiful Matrix
// Submission: https://codeforces.com/contest/263/submission/400298870
// Language: Java 21
// Submitted: 2026-11-29T09:35:11.000Z
// Rating: 800


import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int row = 0;
       int col = 1;
       int[][] mat = new int[5][5];
        for(int i = 0;i<5;i++){
            for(int j  = 0;j<5;j++){
                mat[i][j] = sc.nextInt();
                if(mat[i][j]==1){
                    row = i;
                    col = j;
                }
            }
        }
         int ans = Math.abs(row-2)+Math.abs(col-2);
       System.out.println(ans);
    }
}
