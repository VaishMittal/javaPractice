public class LinearSearch {
    public static void main(String[] args) {
        int[] arr={43,25,55,76,98,76,23,75,48};
        int ans=find(arr,23);
        System.out.println(ans);
        
    }

    static int find(int[] arr,int target){

       if(arr.length==0){
        return -1;
       } 

       for(int i=0;i<arr.length;i++){
        if(arr[i]==target){
            return i;
        }
       }

       return -1;

    }
}
