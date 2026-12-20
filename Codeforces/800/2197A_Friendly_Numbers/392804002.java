// Codeforces: https://codeforces.com/contest/2197/A
// Problem: Friendly Numbers
// Submission: https://codeforces.com/contest/2197/submission/392804002
// Language: Java 21
// Submitted: 2026-10-01T08:04:40.000Z
// Rating: 800
import java.util.*;
public class Main{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int  t = sc.nextInt();
while(t-->0){
int ans = 0;
int x = sc.nextInt();
for(int i = x;i<=x+100;i++){
// count the digit sum 
int ds = 0;
int temp = i;
while(temp!=0){
ds+=temp%10;
temp/=10;
}
if((i-ds)==x){
ans++;
}

}
System.out.println(ans);
}
}
}
