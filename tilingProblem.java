public class tilingProblem {
    public static int tilingproblem(int n){
        if(n==0 || n==1){
            return 1;
        }
        int fnm1 = tilingproblem(n-1);
        int fnm2 = tilingproblem(n-2);
        return fnm1 + fnm2;
    }
    public static void main(String[] args) {
        System.out.println(tilingproblem(2));
    }
}