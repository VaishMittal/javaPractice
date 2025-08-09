import java.util.*;
public class palindrome {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int rev=0,ld;
        int temp=n;
        while(n>0){
            ld=n%10;
            rev=rev*10+ld;
            n=n/10;

        }
        if(temp==rev){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
    }
}
