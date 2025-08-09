
public class findsortedArray {
        public static void main(String[] args) {
            int[] arr={1,2,3,4,5,6};
            boolean ans=sorted(arr,0);
            System.out.println(ans);
        
    }
    static boolean sorted(int[] arr,int idx){
        //base condition
        if(idx==arr.length-1){
            return true;
        }
        //chcking for ascending order
        if(arr[idx]>arr[idx+1]){
            return false;
        }
        return sorted(arr,idx+1);
    }
}