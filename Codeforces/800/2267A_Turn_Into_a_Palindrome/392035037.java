// Codeforces: https://codeforces.com/contest/2267/A
// Problem: Turn Into a Palindrome
// Submission: https://codeforces.com/contest/2267/submission/392035037
// Language: Java 21
// Submitted: 2026-09-25T15:22:54.000Z
// Rating: 800
import java.util.*;
public class Main{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int t = sc.nextInt();
while(t-->0){
 


int n = sc.nextInt();
char c = sc.next().charAt(0);
String s = sc.next();
int  p =0;int q = n-1;
int ans = 0;
while(p<q){
if(s.charAt(p)==s.charAt(q)){
p++;q--;
continue;
 
}
else if(s.charAt(p)!=s.charAt(q) && (s.charAt(p)==c || s.charAt(q)==c)){
ans++;
}
else{
ans+=2;
}
p++;q--;
}
System.out.println(ans);
}
}
}
