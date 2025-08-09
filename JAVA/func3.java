
//print avg of three numbers provided by user
import java.util.Scanner;
public class func3 {
    public static void avgNum(float a,float b,float c){
        float aver=(a+b+c)/3;
        System.out.println(aver);
    }
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        float a =sc.nextInt();
        float b =sc.nextInt();
        float c =sc.nextInt();

        avgNum(a,b,c);
    }
    
}
