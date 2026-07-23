import java.util.Scanner;
public class OddEven {
    public static void main(String[] args) {
        Scanner kk = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = kk.nextInt();
        if (num % 2 == 0) {
            System.out.println("EVEN");
        } else {
            System.out.println("ODD");
        }
       kk.close();
    }
}
