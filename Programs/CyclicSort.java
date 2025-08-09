import java.util.Arrays;

public class CyclicSort {
      public static void main(String[] args) {
            int[] arr={5,3,6,4,1,2};
            sort(arr);
            System.out.println(Arrays.toString(arr));
            
        }
        static void sort(int[] arr){
            int n=arr.length;
            int i=0;
           while(i<n){
            int correct=arr[i]-1;
            if(arr[i]!=arr[correct]){
                swap(arr,i,arr[i]-1);
            }else{
                i++;
            }
           }
        }

        
        static void swap(int[] arr,int first,int second){
            int temp=arr[first];
            arr[first]=arr[second];
            arr[second]=temp;
        }    
    }
    

