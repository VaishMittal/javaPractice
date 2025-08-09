//take input from user unit it wants and print count of positive negative and no. of zeroes in it
import java.util.*;
public class func6 {
    public static void userinput(){
        Scanner sc = new Scanner(System.in);
        int positive=0;
        int negative=0;
        int zeroes=0;
        System.out.println("enter 1 to continue and 0 to stop");
        int input =sc.nextInt();
        while(input==1){
            System.out.println("Enter your number : ");
            int number = sc.nextInt();
 
            if(number>0){
                positive+=1;
            }
            else if(number<0){
                negative+=1;
            }
            else{
                zeroes+=1;
            } 
            System.out.println("enter 1 to continue and 0 to stop");
            input=sc.nextInt(); 
        }
        System.out.println("positive:"+ positive);
        System.out.println("negaive:"+ negative);

        System.out.println("zeroes:"+ zeroes);

    }
    public static void main(String args[]){
        userinput();

    }
    
}
