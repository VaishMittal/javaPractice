import java.util.Arrays;

public class quickSort {
    public static void main(String[] args) {
        int[] arr={5,4,3,2,1,6,7};
        quick(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
        
    }

    static void quick(int[] arr,int low,int high){
        if (low>=high){
            return;
        }
        int mid=(low+high)/2;
        int p= arr[mid];
        int s= low;
        int e= high;
        while(s<=e){
            while(arr[s]<p){
                s++;
            }
            while(arr[e]>p){
                e--;
            }
            if(s<=e){
                int temp=arr[s];
                arr[s]=arr[e];
                arr[e]=temp;
                s++;
                e--;
            }
        }
        quick(arr,low,e);
        quick(arr,s,high);
    }
}
