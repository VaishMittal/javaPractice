public class loop5 {
    public static void main(String args[]){
        System.out.println("INVERTED HALF TRIANGLE");
        int n=5;
        for(int i=0;i<n;i++){
            for(int j=1;j<n-i;j++){
                System.out.print(" ");

            }
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
