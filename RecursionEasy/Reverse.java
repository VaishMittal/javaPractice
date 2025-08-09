
public class Reverse {
    public static void main(String[] args) {
        int n=123421;
        int ans=rev(n);
        System.out.println(ans);
        System.out.println(palindrome(n));
        
        
    }  
    //34567
    static int rev(int n){
        int digits=(int)(Math.log10(n))+1;
        return helper(n,digits);

    }
    static int helper(int n,int digits){
        int l=n%10;
        if(l==n){
            return n;
        }
        return l*(int)(Math.pow(10,digits-1))+helper(n/10,digits-1);

    }
    static boolean palindrome(int n){
        return(n==rev(n));
    }
}
