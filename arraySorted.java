public class arraySorted {
    public static void main(String[] args) {
        int a[] = {1,2,4,3,5,6};
        for(int i=0;i<a.length;i++){
            if(a[i]<a[i+1]){
                System.out.println("Array is sorted.");
                break;
            }
            else{
                System.out.println("Array is not sorted");
            }
        }
    }
}
