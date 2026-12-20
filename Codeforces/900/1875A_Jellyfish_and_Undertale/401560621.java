// Codeforces: https://codeforces.com/contest/1875/A
// Problem: Jellyfish and Undertale
// Submission: https://codeforces.com/contest/1875/submission/401560621
// Language: Java 21
// Submitted: 2026-12-10T11:56:54.000Z
// Rating: 900
import java.util.*;
public class Main
{
public static void main (String[] args)
{
Scanner sc = new Scanner(System.in);
   int t = sc.nextInt();
   while(t-->0){
  int a  = sc.nextInt();
  int b =sc.nextInt();
  int n = sc.nextInt();
  int[] arr = new int [n];
  for(int i = 0;i<n;i++){
      arr[i] = sc.nextInt();
     
  }
  long ans  = b;
  for(int i = 0;i<n;i++){
      ans += Math.min(arr[i],a-1);
  }
   
  System.out.println(ans);
   }
}
}
