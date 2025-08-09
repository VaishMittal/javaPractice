import java.util.*;
class FirstClass{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("write a number for table");
        int n=sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(n+"*"+i+"="+n*i);
        }
    }
}
 // Scanner sc = new Scanner(System.in);
        //String name=sc.nextLine();
        //System.out.println(name);  
        // System.out.println("Calculator");
        // System.out.println("write two numbers");
        // Scanner sc= new Scanner(System.in);
        // int a= sc.nextInt();
        // int b= sc.nextInt();
        // int operator=sc.nextInt();
        // switch (operator){
        //     case 1:System.out.println(a+b);
        //     break;
        //     case 2:System.out.println(a-b);
        //     break;
        //     case 3:System.out.println(a*b);
        //     break;
        //     case 4:System.out.println(a/b);
        //     break;
        //     default:System.out.println("invalid operator");
        // }
