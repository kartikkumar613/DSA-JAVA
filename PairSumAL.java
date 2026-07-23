import java.util.ArrayList;

public class PairSumAL {
    // public static void pairsum(ArrayList<Integer> list,int target){
    //     for(int i=0;i<list.size();i++){
    //         for(int j=i+1;j<list.size();j++){
    //             if(list.get(i)+list.get(j)==target){
    //                 System.out.println("The Sum Pair is: "+"("+list.get(i)+","+list.get(j)+")");
    //                 return;
    //             }
    //         }
    //     }
        
    // }
    // 2 pointer approach(when the arraylist is sorted)
    public static void pairsum(ArrayList<Integer> list,int target){
        int lp =0;
        int rp =list.size()-1;
        while(lp<rp){
            if(list.get(rp)+list.get(lp)==target){
                System.out.println("The Sum Pair is: "+"("+list.get(lp)+","+list.get(rp)+")");
                return;
            }
            else if(list.get(rp)+list.get(lp)<target){
                lp++;
            }else{
                rp--;
            }
        }
        System.out.println("Pair doesnot exist");
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1); list.add(2); list.add(3); list.add(4); list.add(5); list.add(6);
        int target = 5;
        System.out.println(list);
        pairsum(list, target);
    }
}
