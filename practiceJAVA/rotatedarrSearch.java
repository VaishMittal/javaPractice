public class rotatedarrSearch {
    public static void main(String[] args) {
        int[] arr={7,8,9,1,2,3,4,5,6};
        System.out.println(FindInRotatedArr(arr, 6, 0, arr.length-1));
    }
    static int FindInRotatedArr(int[] arr,int target,int s,int e){
        int mid=s+(e-s)/2;
        if(s>e){
            return -1;
        }
        if(target==arr[mid]){
            return mid;
        }
        if(arr[s]<=arr[mid])
        {
            if(target>=arr[s] && target<=arr[mid]){
                return FindInRotatedArr(arr, target, s, mid-1);
            }else{
                return FindInRotatedArr(arr, target, mid+1, e);
            }
        }
       
        if(target>arr[mid] && target<=arr[e]){
            return FindInRotatedArr(arr, target, mid+1, e);
        }

        return FindInRotatedArr(arr, target, s, mid-1);
    }
}
