// Codeforces: https://codeforces.com/contest/2236/A
// Problem: Games on the Train
// Submission: https://codeforces.com/contest/2236/submission/390751643
// Language: Java 21
// Submitted: 2026-09-14T17:33:09.000Z
// Rating: 800
import java.util.*;

public class Main{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int t = sc.nextInt();
while(t-->0){
int n = sc.nextInt();
int [] h = new int[n];
int min = Integer.MAX_VALUE;
int max = Integer.MIN_VALUE;
for(int i = 0;i<n;i++){
h[i] = sc.nextInt();
min = Math.min(min , h[i]);
max = Math.max(max , h[i]);
}

System.out.println(max-min+1);
}
}
}
