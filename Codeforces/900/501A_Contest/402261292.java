// Codeforces: https://codeforces.com/contest/501/A
// Problem: Contest
// Submission: https://codeforces.com/contest/501/submission/402261292
// Language: Java 21
// Submitted: 2026-12-15T10:22:53.000Z
// Rating: 900
import java.util.Scanner;
 
public class Main {
 public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
 
 
         int a = sc.nextInt();
     int b = sc.nextInt();
     int c = sc.nextInt();
     int d = sc.nextInt();
     
     // for this find out the max get that is the formula are the mention and  if the after puttind the value in the formula if the value is greater if any condidate then print their name and the a and b are bith are the divided bu the 500
     // then find out the marks each of the them
     int misha_marks = Math.max((3*a)/10,(a-(a/250)*c));
     int vasya_marks = Math.max((3*b)/10,(b-(b/250)*d));
     // then chack which one has the more point print their name and also both are the same marks and then print the name "Tie"
     if(misha_marks<vasya_marks){
         System.out.println("Vasya");
     }
     else if(misha_marks>vasya_marks){
         System.out.println("Misha");
     }
     else{
         System.out.println("Tie");
     }
         sc.close();
     }
}
