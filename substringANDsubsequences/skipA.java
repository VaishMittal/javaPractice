
public class skipA {
    public static void main(String[] args) {
       skip("","abcadeagha");    
        String ans = skip2("abababababa");
        System.out.println(ans);
        
    }

    static void skip(String ans,String s){
        if (s.isEmpty()){
            System.out.println(ans);
            return;
        }
        char ch=s.charAt(0);
        if(ch=='a'){
            skip(ans,s.substring(1));
        }else{
            skip(ans+ch,s.substring(1));
        }

    }

    static String skip2(String s2){
        if (s2.isEmpty()){
            return "";
        }
        String ans="";
        char ch=s2.charAt(0);
        if (ch=='a'){
            return (skip2(s2.substring(1)));
        }
        else{
            return (ch + skip2(s2.substring(1)));
        }


    }
}
