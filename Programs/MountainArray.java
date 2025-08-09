public class MountainArray {
    public static void main(String[] args) {
        //array should be sorted here
        int[] arr ={2,4,6,8,10,20,30,40,7,6,4,3,2,1};
        int ans=search(arr);
        System.out.println(ans);
        
    }

    static int search(int[] arr){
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
