import java.util.Scanner;

public class maxOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a>b) {
            System.out.println(a+" is greater than "+b);
        }
        else{
            System.out.println(b+" is greater than "+a);
        }
        sc.close();
    }
}
