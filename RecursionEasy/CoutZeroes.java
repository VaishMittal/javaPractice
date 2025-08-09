public class CoutZeroes {
    public static void main(String[] args) {
        int n=1230004;
        int ans=count(n);
        System.out.println(ans);
    }
    static int count(int n){
       return helpercount(n,0);
    }
    static int helpercount(int n,int c){
        int l=n%10;
        if(n==0){
            return c;
        }
        if(l==0){
            return helpercount(n/10, c+1);
        }
        return helpercount(n/10, c);
    }
}
