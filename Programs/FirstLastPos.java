import java.util.Arrays;

public class FirstLastPos {
    public static void main(String[] args) {
        //array should be sorted here
        int[] arr ={5,7,7,8,8,8,9,6,8,10};
        int[] ans=search(arr,8);
        System.out.println(Arrays.toString(ans));
        
    }

    static int[] search(int[] arr,int target){
        int[] ans={-1,-1};
        ans[0]=find(arr,target,true);
        if(ans[0] != -1){
            ans[1]=find(arr,target,false);
        }
        return ans;
    }
    static int find(int[] arr,int target,boolean firstPos){
        int ans=-1;
        int start=0;
        int end=arr.length-1;
       
        while(start<=end){
            int mid=(start+end)/2;

            if(target>arr[mid]){
                start=mid+1;
            }else if(target<arr[mid]){
                end=mid-1;

            }else{
                ans=mid;
                if(firstPos){
                    end=mid-1;
                }else{
                    start=mid+1;
                }
            }
        }
        return ans;
    }


}
