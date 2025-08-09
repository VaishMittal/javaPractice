import java.util.*;
public class func1 {
    public static int sumTwoNum(int a,int b){
        int sum=a+b;
        return (sum);
    }
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("enter two numbers:");
        int a =sc.nextInt();
        int b =sc.nextInt();
        int sumIs =sumTwoNum(a,b);
        System.out.println(sumIs);

    }

    
}
