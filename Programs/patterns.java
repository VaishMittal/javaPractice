public class patterns {
    public static void main(String[] args) {
        pattern10(5);
        
    }

    static void pattern1(int n){
        for (int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void pattern2(int n){
        for (int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern3(int n){
        for (int i=1;i<=n;i++){
            for(int j=n;j>=i;j--){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern4(int n){
        for (int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    static void pattern5(int n){
        for (int i=1;i<=2*n-1;i++){
            int c=i>n ? 2*n-i : i;
            for(int j=1;j<=c;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    
     
    }

    static void pattern6(int n){
        for (int i=1;i<=2*n-1;i++){
            int col = i>n ? 2*n-i : i;
            int space=n-col;
            for(int s=1;s<=space;s++){
                System.out.print(" ");
            }
            for(int j=1;j<=col;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    
     
    }
// and 8 are same

    static void pattern7(int n){
        for (int i=1;i<=n;i++){
            int a=i;
            int space=n-i;
            for(int s=1;s<=space;s++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print(a);
                if(a>1){
                    a--;
                }else{
                    a++;
                }
            }
            System.out.println();
        }
    
     
    }
    static void pattern8(int n){
        for (int i=1;i<=n;i++){
            int space=n-i;
            for(int s=1;s<=space;s++){
                System.out.print(" ");
            }
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }
            for(int j=2;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    
     
    }

    static void pattern9(int n){
        for (int i=1;i<2*n;i++){
            int c= i>n ? 2*n-i : i;
            int space=n-c;
            for(int s=1;s<=space;s++){
                System.out.print(" ");
            }
            for(int j=c;j>=1;j--){
                System.out.print(j);
            }
            for(int j=2;j<=c;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    
     
    }
    static void pattern10(int n){
        int original=n;
        n=n*2;
        for(int i=0;i<=n;i++){
            for(int j=0;j<=n;j++){
                int atEveryIndex=original-Math.min(Math.min(i,j),Math.min(n-i,n-j));
                System.out.print(atEveryIndex +" ");
            }
            System.out.println();
        }
    }

}
