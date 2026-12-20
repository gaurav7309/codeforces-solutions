// Codeforces: https://codeforces.com/contest/2289/A
// Problem: Problem from Dolgoderevenskoye
// Submission: https://codeforces.com/contest/2289/submission/399472008
// Language: Java 21
// Submitted: 2026-11-22T10:45:28.000Z
import java.util.Scanner;
public class Main {
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int t = sc.nextInt();
while(t-- > 0){
long x = sc.nextLong();

if(x%4==2){
System.out.println("No");
}
else{

System.out.println("Yes");
}

}
sc.close();
}
}
