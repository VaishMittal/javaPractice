
public class subseq {
    public static void main(String[] args) {
        seq("","abc");
        
    }

    //p =>processed and u is unprocessed
    //first we take a char and second we ignore and at last when u got empty we will print the p
    static void seq(String p,String u){
        if(u.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch=u.charAt(0);
        seq(p+ch,u.substring(1));
        seq(p,u.substring(1));

    }
    
}
