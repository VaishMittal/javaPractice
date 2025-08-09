public class LongestSubstring {
    public static void main(String[] args) {
        String s="abcdabcdefghijaabcde";
        System.out.println(WithoutRepeated(s));
        
    }
    static int WithoutRepeated(String s){
        int n=s.length();
        int res=0;
        for(int i=0;i<n;i++){
           boolean[] arr = new boolean[26];
           for(int j=i;j<n;j++){
              if(arr[s.charAt(j)-'a']==true){
                break;
              }else{
                arr[s.charAt(j)-'a']=true;
                res=Math.max(res,j-i+1);
              }
           }
        }
        return res;
    }

}
//aabcd
//t