
import java.util.Scanner;
public class First {
    public static void main(String[] args){
         Scanner obj = new Scanner(System.in);
        //  System.out.println(obj.nextLine() + "yahoo");
        //  System.out.println("hi hello hi");
        //armstrong number
        int n =obj.nextInt();
        int original=n;
        int sum=0;
       while(n>0){
        int rem = n%10;
        sum=sum+(rem*rem*rem);
        n=n/10;
       }
       if(original==sum){
        System.out.println("yes,it is armstrong");
       }
       else{
        System.out.println("no,it is not armstrong");

       }
    }
    
}
