// Codeforces: https://codeforces.com/contest/2260/A
// Problem: Monocarp's Contest
// Submission: https://codeforces.com/contest/2260/submission/390496184
// Language: Java 21
// Submitted: 2026-09-12T19:37:18.000Z
// Rating: 800

import java.util.*;

public class Main{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int t = sc.nextInt();

while(t-->0){
int n = sc.nextInt();
int[] a = new int[n];

for(int i = 0;i<n;i++){
a[i] = sc.nextInt();
}

if(a[0]==0 && a[n-1]==0){
System.out.println(0);
}
else if(a[0]==0 && a[n-1]==1){
int zero = 0;
for(int i = 1;i<n;i++){
if(a[i]==0){
zero++;
}
}
if(zero>=1){
System.out.println(1);
}
else{
System.out.println(-1);
}
}
else if(a[0]==1 && a[n-1]==0){
int zero = 0;
for(int i = 0;i<n-1;i++){
if(a[i]==0){
zero++;
}
}
if(zero>=1){
System.out.println(1);
}
else{
System.out.println(-1);
}
}
else if(a[0]==1 && a[n-1]==1){
int zero = 0;
for(int i = 1;i<n-1;i++){
if(a[i]==0){
zero++;
}
}
if(zero>=2){
System.out.println(2);
}
else{
System.out.println(-1);
}
}
else{
System.out.println(-1);
}
}
}
}

