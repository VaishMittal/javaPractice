public class EvenNoDigit {
    public static void main(String[] args) {
        int[] arr={12,345,20,600,7896,1000};
        System.out.println(evennum(arr));

    }
    static int evennum(int[] arr){
        int count=0;
        for(int i=0;i<arr.length;i++){
            int digit=find_digit(arr[i]);
            if(digit%2==0){
                count++;
            }
        }
        return count;
       
    }

    static int find_digit(int num){

        return (int)(Math.log10(num))+1;

    //or

        // int digit=0;
        // if(num<0){
        //     num=num*-1;
        // }
        // if(num==0){
        //     return 1;
        // }
        // while(num>0){
        //     digit++;
        //     num=num/10;
        // }
        // return digit;
    }
}
