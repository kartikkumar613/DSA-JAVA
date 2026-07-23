import java.util.Scanner;

public class bubbleSort {
    public static void bubblesort(int a[]){
        for(int i=0;i<a.length-1;i++){
            for(int j=0;j<a.length-1-i;j++){
                int temp;
                if(a[j]>a[j+1]){
                    temp = a[j+1];
                    a[j+1] = a[j];
                    a[j] = temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array:");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.print("Enter the elements:");
        for(int i=0;i<n;i++){
             a[i] =  sc.nextInt();
        }
        bubblesort(a);
        System.out.print("sorted array:");
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
        sc.close();
    }
}
