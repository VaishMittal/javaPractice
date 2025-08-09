import java.util.Arrays;

public class recBubble {
    public static void main(String[] args) {
        int[] arr={8,5,3,4,10,6,2,7,9,1};
        bubble(arr,10,0);
        System.out.println(Arrays.toString(arr));
        
    }
    static void bubble(int[] arr,int n,int ind){
        if(n==0){
            return;
        }
        if(ind<n-1  ){
            if(arr[ind]>arr[ind+1]){
                int temp=arr[ind];
                arr[ind]=arr[ind+1];
                arr[ind+1]=temp;
            }
            bubble(arr,n,ind+1);

        }
     else{
            bubble(arr,n-1,0);

        }
    }
}
