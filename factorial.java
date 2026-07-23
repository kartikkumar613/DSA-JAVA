public class factorial {
    public static int printFac(int n){
        if(n==0){
            return 1;
        }
         printFac(n-1);
        int fn = n * printFac(n-1);
        return fn;
    }
    public static void main(String[] args) {
        System.out.println(printFac(5));
    }
}
