import java.util.*;
public class func2 {
    public static void factOfNum(int n){
        if(n<0){
            System.out.println("Invalid Number");
            return;
        }
        int fact=1;
        for(int i=n;i>=1;i--){
            fact=fact*i;
        }
        System.out.println(fact);
        return;

    }
    public static void main(String args[]){
        System.out.println("enter a number :");
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        factOfNum(n);

    }
    
}

