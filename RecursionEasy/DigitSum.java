public class DigitSum {
    public static void main(String[] args) {
        int n=1234;
        int ans=sum(n);
        System.out.println(ans);
    }
    static int sum(int n){
        if(n%10==n){
            return n;
        }
        int l=n%10;
        return(l+sum(n/10));
    }
}
