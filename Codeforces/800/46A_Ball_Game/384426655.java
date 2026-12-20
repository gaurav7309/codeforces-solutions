// Codeforces: https://codeforces.com/contest/46/A
// Problem: Ball Game
// Submission: https://codeforces.com/contest/46/submission/384426655
// Language: Java 21
// Submitted: 2026-07-26T17:23:30.000Z
// Rating: 800
import java.util.*;
public class code46A {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int n = sc.nextInt();
     int[] arr = new int[n];
     int temp = 1; int p = 0;
     for(int i = 1;i<n;i++){
       arr[p] = i+temp;
       temp = arr[p];
       if(temp>n){
       arr[p] =   temp%n;
       temp = arr[p];
       }
       p++;
     }
     for(int i = 0;i<n-1;i++) {
         System.out.print(arr[i]+" ");
     }
    }
}
