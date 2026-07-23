public class subarray {
    public static void PrintSubarray(int a[]){
        for(int i=0;i<a.length;i++){
            int start = i;
            for(int j=0;j<a.length;j++){
                int end = j;
                for(int k=start;k<end;k++){
                    System.out.print(a[k]+" ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int a[] = {1,2,3,4,5};
        PrintSubarray(a);
    }
}
