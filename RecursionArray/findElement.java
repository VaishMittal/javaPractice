public class findElement {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        boolean ans=find(arr,3,0);
        System.out.println(ans);
    }
    static boolean find(int[] arr,int target,int index){
        if(index==arr.length){
            return false;
        }
        return(arr[index]==target || find(arr,target,index+1));
    }
}
