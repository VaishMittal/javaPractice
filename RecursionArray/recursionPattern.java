public class recursionPattern {
    public static void main(String[] args) {
        pattern(5,5);
        rightTriangle(5,5);
        
    }
    static void pattern(int r,int c){
        if (r==0){
            return;
        }
        if(c<r){
            System.out.print("*");
            pattern(r,c+1);
        }
        else{
            System.out.println();
            pattern(r-1,0);
        }
    }
    static void rightTriangle(int r,int c){
        if(r==0){
            return;
        }
        if(c<r){
            rightTriangle(r,c+1);
            System.out.print("*");
        }
        else{
            rightTriangle(r-1,0);
            System.out.println();
        }
    }
}
