public class firstOccurance {
    public static int firstoccur(int a[],int i,int key){
        if(i == a.length-1){
            return -1;
        }
        if(a[i]==key){
            return i;
        }
        return firstoccur(a, i+1, key);
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,2,5,3,6,5};
        System.out.println(firstoccur(arr, 0, 3));
    }
}
