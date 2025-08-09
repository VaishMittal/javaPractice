import java.util.*;
public class subseqSumK{
    public static  void main(String[] args){
        int[] arr = {2,1,3,2};
        int n=arr.length;
        List<Integer> ans = new ArrayList<>();
        int targetsum=4;
        printSub(0,arr,n,ans,0,targetsum);
    }

    static void printSub(int idx,int[] arr,int n,List<Integer> cur,int sum,int target){
        if(idx>=n){
            if(sum==target){
                System.out.println(cur);
            }
            return;
        }

        cur.add(arr[idx]);
        sum=sum+arr[idx];
        printSub(idx+1,arr,n,cur,sum,target);
        sum=sum-arr[idx];
        cur.remove(cur.size()-1);
        printSub(idx+1,arr,n,cur,sum,target);
    }
}