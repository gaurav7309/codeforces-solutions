// Codeforces: https://codeforces.com/contest/2289/B
// Problem: Problem from Chebarkul
// Submission: https://codeforces.com/contest/2289/submission/399476052
// Language: Java 21
// Submitted: 2026-11-22T11:02:44.000Z
import java.util.Scanner;
public class Main {
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int t = sc.nextInt();
while(t-- > 0){
int n  = sc.nextInt();
int k = sc.nextInt();
int [] a =  new int[n];
for(int i = 0;i<n;i++){
a[i] = sc.nextInt();


}


int [] prefix = new int [n];
for(int i = 1;i<n;i++){
prefix[i] = prefix[i-1];
if(a[i]!=a[i-1]){
prefix[i]++;
}
}

int ans = 0;

for(int i  =  0;i<k;i++){
int left = i;
int right = n-k+i;
int changes = prefix[right]-prefix[left];
if(changes==0){
ans++;
}
}
System.out.println(ans);

}
sc.close();
}
}
