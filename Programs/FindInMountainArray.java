//find the min index of target
public class FindInMountainArray {
    public static void main(String[] args) {
        //array should be sorted here
        int[] arr ={1,2,4,5,6,3,2,1};
        int ans=search(arr,3,0,findPeak(arr));
        if(ans ==-1){
          ans=search(arr,3,findPeak(arr),arr.length-1);
        }
        System.out.println(ans);
        
    }

    static int search(int[] arr,int target,int start,int end){
       
        while(start<=end){
            int mid=(start+end)/2;

            if(target>arr[mid]){
                start=mid+1;
            }else if(target<arr[mid]){
                end=mid-1;
            }else{
                return mid;
            }
        }
        return -1;
    }
    static int findPeak(int[] arr){
        int start=0;
        int end=arr.length-1;
       
        while(start<end){
            int mid=(start+end)/2;

            if(arr[mid]>arr[mid+1]){
                end=mid;
            }else{
                start=mid+1;
            }
        }
        return start;


}
}
