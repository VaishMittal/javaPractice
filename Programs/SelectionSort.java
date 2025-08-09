import java.util.Arrays;

public class SelectionSort {
        public static void main(String[] args) {
            int[] arr={23,67,45,90,12,54,26};
            sort(arr);
            System.out.println(Arrays.toString(arr));
            
        }

        static void sort(int[] arr){
            int n=arr.length;
            for(int i=0;i<n;i++){
                int last =arr.length-i-1;
                int max=maximum(arr,0,last);
                swap(arr,max,last);
            }
            }

        static int maximum(int[] arr,int start,int end){
            int max=start;
            for(int i=start;i<=end;i++){
                if(arr[i]>arr[max]){
                    max=i;
                }
            }
            return max;
        }
        static void swap(int[] arr,int first,int second){
                int temp=arr[first];
                arr[first]=arr[second];
                arr[second]=temp;
            }
    }
    