public class CeilingOfNum {
    public static void main(String[] args) {
        int[] arr ={2,4,6,8,9,20,30,47,89};
        int ans=search(arr,34);
        System.out.println(ans);
    }
    static int search(int[] arr,int target){

        //if target is the greatest no.in an array and it is ot present

        if(target>arr[arr.length-1]){
            return -1;
        }

        int start=0;
        int end=arr.length-1;
       

        while(start<=end){
            int mid=start+(end-start)/2;

            if(target>arr[mid]){
                start=mid+1;
            }else if(target<arr[mid]){
                end=mid-1;
            }else{
                return mid;
            }
        }
        return start;
        //for floor ques we just return the end;
    }
}
 