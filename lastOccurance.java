public class lastOccurance {
    public static int lastoccur(int a[],int i,int key){
        if(i==a.length){
            return -1;
        }
        int isFound = lastoccur(a, i+1, key);
        if(isFound == -1 && a[i] == key){
            return i;
        }

        return isFound;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,3,4,2,5};
        System.out.println(lastoccur(arr, 0,5));
    }
}
