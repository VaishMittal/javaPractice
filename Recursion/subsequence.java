import java.util.*;
public class subsequence{
    public static  void main(String[] args){
        int[] arr = {2,1,3,2};
        int n=arr.length;
        List<Integer> ans = new ArrayList<>();
        printSub(0,arr,n,ans);
    }

    static void printSub(int idx,int[] arr,int n,List<Integer> cur){
        if(idx>=n){
            System.out.println(cur);
            return;
        }
        // printSub(idx+1,arr,n,cur);
        // cur.add(arr[idx]);
        // printSub(idx+1,arr,n,cur);
        // cur.remove(cur.size()-1);

        cur.add(arr[idx]);
        printSub(idx+1,arr,n,cur);
        cur.remove(cur.size()-1);
        printSub(idx+1,arr,n,cur);
    }
}