import java.util.ArrayList;

public class ReverseOfAL {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
         list.add(1);//O(1)
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.print("Normal List: ");
        System.out.println(list);
        int i=0;
        int j=list.size()-1;
        while(i != j){
            int temp = list.get(i);
            list.set(i,list.get(j));
            list.set(j, temp);
            i++; j--;

        }
        // for(int k=0;k<list.size();k++){
        //     System.out.print(list.get(k)+" ");
        // }
        System.out.print("Reversed List: ");
        System.out.println(list);
    }
}
