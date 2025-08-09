import java.util.Arrays;

public class quickSort {
    public static void main(String[] args) {
        int[] arr = {3,1,6,2,9,6,8,7,5};
        sort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));

    }
    public static void sort(int[] arr,int low,int high){
        if(low<high){
            int partitionIdx = partition(arr,low,high);
            sort(arr,low,partitionIdx-1);
            sort(arr,partitionIdx+1,high);
        }
    }
    
    public static int partition(int[]arr,int low,int high){
        int pivot=arr[low];
        int start=low;
        int end=high;
        while(start<end){
            while(arr[start]<=pivot && start<high){
                start++;
            }
            while(arr[end]>pivot && end>low){
                end--;
            }
            if(start<end){
                int temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
            }
        }
        int temp=arr[low];
        arr[low]=arr[end];
        arr[end]=temp;

        return end;
    }
}
