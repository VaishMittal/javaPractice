public class string2 {
    public static void main(String args[]){
// REVERSE THE STRING
        StringBuilder sb = new StringBuilder("vaishnavi");

        for(int i=0;i<sb.length()/2; i++){
            int front=i;
            int back=sb.length()-1-i;
            char frontChar=sb.charAt(front);
            char backChar=sb.charAt(back);

            sb.setCharAt(front,backChar);
            sb.setCharAt(back,frontChar);
        }
        System.out.println(sb);


        // StringBuilder sb = new StringBuilder("Hood");
        // System.out.println(sb);

        // System.out.println(sb.charAt(0));
        // sb.setCharAt(0,'M');
        // System.out.println(sb);

        // sb.insert(0,"Happyhappy");
        // System.out.println(sb);

        // sb.delete(5,10);
        // System.out.println(sb);

        // sb.append("YEAAAAA");
        // System.out.println(sb);
    }
    
}
