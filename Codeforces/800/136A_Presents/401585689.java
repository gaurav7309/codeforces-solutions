// Codeforces: https://codeforces.com/contest/136/A
// Problem: Presents
// Submission: https://codeforces.com/contest/136/submission/401585689
// Language: Java 21
// Submitted: 2026-12-10T15:21:08.000Z
// Rating: 800


import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main{
    public  static class pair{
        int value;
        int idx;
        pair(int value,int idx){
            this.value = value;
            this.idx = idx;
        }

    }
  public   static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] a = new int[n];
        for(int  i = 0;i<n;i++){
            a[i] = sc.nextInt();
        }
        var pq = new PriorityQueue<pair>((a1,b) ->{


                return Integer.compare(a1.value,b.value);

      });
        // for finding the minimum value out of the all the ele if the ele are the greater is the lookk then after look the seciond laegest and then so on
      for(int i = 0;i<n;i++){
          pq.add(new pair(a[i],i+1));
      }

      int [] arr = new int [n];
      int j = 0;
      // then find out the mas ele and then remvoe form the det
      while(!pq.isEmpty()){
          pair use = pq.poll();
          arr[j++] = use.idx;

      }
     for(int i = 0;i<arr.length;i++){
         System.out.print(arr[i]);
         if(i!=arr.length-1) {
             System.out.print(" ");
         }
     }
    }
}
