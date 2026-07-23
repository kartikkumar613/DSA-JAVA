import java.util.Scanner;
    
public class binarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[50];
        System.out.print("Enter the size of array: ");
        int size = sc.nextInt();
        System.out.print("Enter "+size+" elements: ");
        for(int i=0;i<size;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the element to find: ");
        int key = sc.nextInt();
        int start = 0;
        int end = size-1;
        while(start <= end){
            int mid = (start+end)/2;
            if(arr[mid] == key){
                System.out.println("Element found at index "+mid);
                break;
            }
            else if(arr[mid] > key){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        sc.close();
    }
}
