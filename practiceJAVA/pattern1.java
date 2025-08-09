public class pattern1 {
    public static void main(String[] args){
        pat1(5);

    }
    static void pat1(int n){
        if(n==0){
            return;
        }
        for (int i=0;i<n;i++){
            System.out.print("*");
        }
        System.out.println();
        pat1(n-1);
    }
}
