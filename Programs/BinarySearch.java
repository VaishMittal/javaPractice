public class BinarySearch {
    public static void main(String[] args) {
        //array should be sorted here
        int[] arr ={2,4,6,8,9,20,30,47,89};
        int ans=search(arr,99);
        System.out.println(ans);
        
    }

    static int search(int[] arr,int target){
        int start=0;
        int end=arr.length-1;
       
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
}
