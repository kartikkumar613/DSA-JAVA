import java.util.ArrayList;

public class PairSumonRotatedAL {
    public static void sumPair(ArrayList<Integer> list,int target){
        int bp = -1;
       for(int i=0;i<list.size();i++){
        if(list.get(i)>list.get(i+1)){
             bp = i;
             break;
        }
       }
       int lp = bp+1;
       int rp = bp;
       while(lp!=rp){
            if(list.get(rp)+list.get(lp)==target){
                System.out.println("The Sum Pair is: "+"("+list.get(lp)+","+list.get(rp)+")");
                return;
            }
            else if(list.get(rp)+list.get(lp)<target){
                lp = (lp+1)%list.size();
            }
            else{
                rp = (list.size()+rp-1)%list.size();
            }
       }
       System.out.println("Pair does not exist");
        
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(11); list.add(15); list.add(6); list.add(8); list.add(9); list.add(10);
        int target = 16;
        sumPair(list, target);
    }
    
}