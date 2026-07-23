public class GridWays {
    public static int countways(int i,int j,int m,int n){
        if(i==n-1 && j==m-1){
            return 1;
        }
        else if(i==n || j==n){
            return 0;
        }
        return countways(i+1, j, m, n)+countways(i, j+1, m, n);
    }
    public static void main(String[] args) {
        int n=3,m=3;
        System.out.println(countways(0, 0, m, n));
    }
}
