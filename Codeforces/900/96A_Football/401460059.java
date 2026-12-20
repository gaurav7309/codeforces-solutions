// Codeforces: https://codeforces.com/contest/96/A
// Problem: Football
// Submission: https://codeforces.com/contest/96/submission/401460059
// Language: Java 21
// Submitted: 2026-12-09T13:59:25.000Z
// Rating: 900
import java.util.*;
 
public class Main
{
public static void main (String[] args) 
{
 
// 1000000001 yes this is the condiion where is teh  danger is the happens
   
Scanner sc  = new Scanner(System.in);
String s = sc.next();
int n = s.length();
boolean  flag = true;
for(int i = 0;i<n;i++){
    int c = 0;
    for(int j = i;j<n;j++){
       if(s.charAt(i)==s.charAt(j)){
           c++;
       }
      else{
       break;
      }
    }
    if(c==7){
        System.out.println("YES");
        flag = false;
        break;
    }
}
if(flag){
System.out.println("NO");
}
}
}
