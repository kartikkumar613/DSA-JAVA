import java.util.Scanner;

public class ArrayCC {
    public static void main(String[] args) {
        int marks[] = new int[50];
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the elements: ");
        for(int i=0;i<5;i++){
            marks[i] = sc.nextInt();
        }
        System.out.println("Elements of array is:");
        for(int i=0;i<5;i++){
            System.out.print(marks[i]+" ");
        }
        sc.close();
    }
}
