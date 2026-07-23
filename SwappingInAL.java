import java.util.ArrayList;

public class SwappingInAL {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
         list.add(2);//O(1)
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);
        System.out.println(list);
        int idx1 = 1, idx2 = 3;
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
        System.out.println(list);
    }
}
