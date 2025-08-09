import java.util.Arrays;

public class selectionRec {
    public static void main(String[] args) {
        int[] arr={8,5,3,4,10,6,2,7,9,1};
        selection(arr,10,0,0);
        System.out.println(Arrays.toString(arr));
        
    }
    static void selection(int[] arr,int n,int ind,int max){
        if(n==0){
            return;
        }
        if(ind<n){
            if(arr[ind]>arr[max]){
                selection(arr,n,ind+1,ind);
            }else{
                selection(arr,n,ind+1,max);
            }
        }
        else{
            int temp=arr[max];
            arr[max]=arr[n-1];
            arr[n-1]=temp;
            selection(arr,n-1,0,0);

        }
    }
}
