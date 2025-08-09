public class MaxIn2d {
     public static void main(String[] args) {
        int[][] arr={
            {10,20,900},
            {40,60,550,30,440},
            {70,80,90}
        };
        int ans =maxval(arr);
        System.out.println(ans);
    }
    static int maxval(int[][] arr){

        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){

             if(arr[i][j]>max){
                max=arr[i][j];
               
            }
         }
        }
        return max;
    }
    
}
