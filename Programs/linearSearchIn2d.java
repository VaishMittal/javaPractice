import java.util.Arrays;

public class linearSearchIn2d {
    public static void main(String[] args) {
        int[][] arr={
            {10,20,900},
            {40,60,550,30,440},
            {70,80,90}
        };
        int target=30;
        int[] ans =find(arr,target);
        System.out.println(Arrays.toString(ans));
    }
    static int[] find(int[][] arr,int target){
        if(arr.length==0){
            return new int[]{-1,-1};
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
             if(arr[i][j]==target){
                return new int[]{i,j};
            }
         }
        }
        return new int[]{-1,-1};
    }
}
