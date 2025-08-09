import java.util.ArrayList;
public class permute {
    public static void main(String[] args) {
        String s="abc";
        permutations("",s);
        ArrayList<String> ans= permutationList("", s);
        System.out.println(ans);
        
    }

    static void permutations(String p,String u){
        if (u.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = u.charAt(0);
        for (int i=0;i<=p.length();i++){
            String f= p.substring(0,i);
            String s= p.substring(i);
            String newp=f+ch+s;
            permutations(newp,u.substring(1));
        }


    }


    // permutation with a list

    
    static ArrayList<String> permutationList(String p,String u){
        if (u.isEmpty()){
            ArrayList<String> list =new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = u.charAt(0);
        ArrayList<String> ans =new ArrayList<>();

        for (int i=0;i<=p.length();i++){
            String f= p.substring(0,i);
            String s= p.substring(i);
            String newp=f+ch+s;
            ans.addAll(permutationList(newp,u.substring(1)));
        }
        return ans;


    }
}
