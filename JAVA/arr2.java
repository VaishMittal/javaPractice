import java.util.*;
public class arr2 {
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the size");
        int n=sc.nextInt();
        int arr[]=new int[n];
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        System.out.println("enter the values of the array");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //finding minimum value in an array
        for(int i=0;i<n;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.print("minimum value is :");
        System.out.println(min);
        // finding maximum value
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.print("maximum value is :");
        System.out.println(max);

    }
    
}
