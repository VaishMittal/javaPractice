public class RichCustomer {
    public static void main(String[] args) {
        int[][] arr={
            {1,2,3},
            {4,3,6},
            {2,2,2}
        };
        System.out.println(rich(arr));
    }

    static int rich(int[][]arr){
        
      
        int max=Integer.MIN_VALUE;
        for(int[] cust:arr){
            int sum=0;
            for(int bank:cust){
                
                sum+=bank;
            }
          
            if(sum>max){
                max=sum;
            }
        }
        return max;
    }
}
