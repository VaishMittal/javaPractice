// package CompanyQues;

import java.util.ArrayList;
import java.util.Arrays;

public class mobileKeypadSubstring {
    public static void main(String[] args){
        keypad("","12");
        ArrayList<String> ans = keypadretList("","12");
        System.out.println(ans);
 
    }
    public static void keypad(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        int dig =up.charAt(0)-'0';
        for (int i=(dig-1)*3; i<dig*3; i++){
            char ch=(char)('a'+ i);
            keypad(p+ch,up.substring(1));
        }
    }


    public static ArrayList<String> keypadretList(String p,String up){
        if(up.isEmpty()){
            ArrayList<String> list =new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> list =new ArrayList<>();
        int dig =up.charAt(0)-'0';
        for (int i=(dig-1)*3; i<dig*3; i++){
            char ch=(char)('a'+ i);
            list.addAll(keypadretList(p+ch,up.substring(1)));
        }
        return list;
    }
}
