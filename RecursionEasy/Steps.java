

public class Steps {
    public static void main(String[] args) {
        int ans=findSteps(1234);
        System.out.println(ans);
        
    }
    static int findSteps(int n){
       return helper(n,0);
    }
    static int helper(int n,int c){
        if(n==0){
            return c;
        }

        if(n%2==0){
           return helper(n/2,c+1);
        }else{
           return helper(n-1,c+1);
        }
    }
}

