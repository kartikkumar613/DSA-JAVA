
public class findSubsets {
    public static void subsets(String str,String ans,int i){
        //base case
        if(i == str.length()){
            System.out.println(ans);
            return;
        }
        subsets(str, ans+str.charAt(i), i+1);
        subsets(str, ans, i+1);
    }
    public static void main(String[] args) {
        String str = "abc";
        String ans = "";
        subsets(str, ans, 0);
    }
    
}