// package CompanyQues;

import java.util.ArrayList;

public class DiceMakesFour {
    public static void main(String[] args) {
        dice("",4);
        ArrayList<String> ans =diceretList("",4 );
        System.out.println(ans);
        
    }
    //all of combinations that can make 4 like 1111,121,112,211,22,4,13...etc 
    public static void dice(String p,int target){
        if(target==0){
            System.out.println(p);
            return;
        }
        for (int i=1;i<=6 && i<=target;i++){
            dice(p+i,target-i);
        }
    }

    public static ArrayList<String> diceretList(String p,int target){
        if(target==0){
            ArrayList<String> list =new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list =new ArrayList<>();

        for (int i=1;i<=6 && i<=target;i++){
            list.addAll(diceretList(p+i,target-i));
        }
        return list;
    }
    
}
