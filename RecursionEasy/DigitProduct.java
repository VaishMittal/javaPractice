public class DigitProduct {
    public static void main(String[] args) {
        int n=1234;
        int ans=product(n);
        System.out.println(ans);
    }
    static int product(int n){
        if(n==0){
            return 0;
        }
        if(n%10==n ){
            return n;
        }
        int l=n%10;
        return(l*product(n/10));
    }
}
