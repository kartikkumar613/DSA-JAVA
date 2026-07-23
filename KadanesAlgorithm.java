public class KadanesAlgorithm {
    public static void kadanes(int a[]) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;
        for (int i = 0; i < a.length; i++) {
            cs = cs + a[i];
            if (cs < 0) {
                cs = ms;
            }
            ms = Math.max(ms, cs);
        }
        System.out.println("Max Sum :" + ms);
    }

    public static void main(String[] args) {
        int a[] = { 2, 4, 6, 8, 10 };
        kadanes(a);
    }
}
