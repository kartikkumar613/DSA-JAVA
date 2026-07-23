import java.util.Arrays;
import java.util.Scanner;
public class inbuiltSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of array:");
        int n =sc.nextInt();
        int a[] = new int[n];
        System.out.print("Enter the array:");
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        Arrays.sort(a);
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        sc.close();
    }
}