public class GreaterThanTarget {
    public static void main(String[] args) {
        char[] arr ={'a','f','j','m','p','r','x'};
        int ans=search(arr,'z');
        System.out.println(ans);
    }
    static int search(char[] arr,int target){

        int start=0;
        int end=arr.length-1;
       

        while(start<=end){
            int mid=start+(end-start)/2;

            if(target<arr[mid]){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return start%arr.length; //we use mod bcoz of array wrap ans
        //for floor ques we just return the end;
    }
    
}
