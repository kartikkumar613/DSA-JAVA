import java.util.ArrayList;

public class MaximumWaterAL {
    // public static int maxWaterContained(ArrayList<Integer> list){
    //     int maxArea = Integer.MIN_VALUE;
    //     for(int i=0;i<list.size();i++){
    //         for(int j=i+1;j<list.size();j++){
    //             int waterArea = Math.min(list.get(i), list.get(j)) * (j-i);
    //             if(maxArea < waterArea){
    //                 maxArea = waterArea;
    //             }
    //         }
    //     }
    //     return maxArea;
    // }

    // 2 pointer approach
    public static int maxWaterContained(ArrayList<Integer> list){
        int maxArea = 0;
        int lp=0;
        int rp=list.size()-1;
        while(lp<rp){
            int waterArea = Math.min(list.get(lp),list.get(rp)) * (rp-lp);
            maxArea = Math.max(maxArea, waterArea);
            if(list.get(lp)<list.get(rp)){
                lp++;
            }else{
                rp--;
            }
        }
        return maxArea;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1); list.add(8); list.add(6); list.add(2); list.add(5); list.add(4);
        list.add(8); list.add(3); list.add(7);
        System.out.println(list);
        int maxWater = maxWaterContained(list);
        System.out.println("Maximum water contained is: "+maxWater);
    }
}
