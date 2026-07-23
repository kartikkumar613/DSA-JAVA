import java.util.ArrayList;
public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        //add elements
        list.add(1);//O(1)
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        list.add(1, 9);//O(n)

        System.out.println(list);
        //get elements
        // System.out.println(list.get(2));
        // //remove elements
        // list.remove(2);
        // System.out.println(list);
        // //set elements
        // list.set(2, 10);
        // System.out.println(list);
        // //contains elements
        // System.out.println(list.contains(1));
        // System.out.println(list.contains(11));

    }
}
