
import java.util.*;
public class countSubseq{
    public static  void main(String[] args){
        int[] arr = {2,1,3,2};
        int n=arr.length;
        System.out.println(count(0,arr,n));
    }

    static int count(int idx,int[] arr,int n){
        if(idx>=n){
            return 1;
        }

        int l=count(idx+1,arr,n);
        int r=count(idx+1,arr,n);
        return l+r;
    }
}
