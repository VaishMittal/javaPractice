public class findSort {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        boolean ans=find(arr,0);
        System.out.println(ans);
    }

    static boolean find(int[] arr,int index){
        if ( index==arr.length-1){
            return true;
        }
        return(arr[index]<arr[index+1] && find(arr,index+1));
    }
}
