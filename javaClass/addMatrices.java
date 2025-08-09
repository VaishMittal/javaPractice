public class addMatrices{
    public static void main(String args[]){
        int a[][] ={{10,5,2},{6,8,3},{6,4,9}};
        int b[][]={{1,2,3},{4,5,6},{9,8,7}};
        int c[][]=new int[3][3];
        for (int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                c[i][j]=a[i][j]+b[i][j];
            }
        }
        for (int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }

        
    }
} 