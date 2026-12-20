// Codeforces: https://codeforces.com/contest/427/A
// Problem: Police Recruits
// Submission: https://codeforces.com/contest/427/submission/401563069
// Language: Java 21
// Submitted: 2026-12-10T12:19:28.000Z
// Rating: 800


import java.util.Scanner;

public class Main {
   public  static void main( String[] args) {
       Scanner sc  =  new Scanner(System.in);
       int n = sc.nextInt();
       int [] a  = new int[n];
       for(int i = 0;i<n;i++){
           a[i] = sc.nextInt();
       }
       int ans =  0 ;
       int pos = 0;
       // then chack hwmany are the creme and the and teh howmany of the pollic are the free fo that they can not handel the crime that crome we ahve tot count
       for(int i = 0;i<n;i++){
           if(a[i]==-1){
               if(pos==0){
                   ans++;
               }
               else{
                   pos--;
               }
           }
           else{
               pos+=a[i];
           }
       }
       System.out.println(ans);
    }
}
