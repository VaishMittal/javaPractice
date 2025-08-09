import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr={23,67,45,90,12,54,26};
        sort(arr);
        System.out.println(Arrays.toString(arr));
        
    }
    static void sort(int[] arr){
        int n=arr.length;
        boolean flag;
        for(int i=0;i<n;i++){
            flag=false;
            for(int j=1;j<n-i;j++){
                if(arr[j]<arr[j-1]){
                   // swap(arr[j],arr[j-1]);
                   int temp=arr[j];
                   arr[j]=arr[j-1];
                   arr[j-1]=temp;
                   flag=true;

                }
            }
            if(!flag){
                break;
            }
        }
    }
    // static int[] swap(int x,int y){
    //     int temp=x;
    //     x=y;
    //     y=temp;
    //     int ans[]={x,y};
    //     return ans;
    // }
 
}
