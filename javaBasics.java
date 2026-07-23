import java.util.Scanner;

public class javaBasics {
    public static void main(String[] args) {
        System.out.println("1 for Addition");
        System.out.println("2 for subtraction");
        System.out.println("3 for multiplication");
        System.out.println("4 for division");
       Scanner kk = new Scanner(System.in);
       System.out.print("Enter the two numbers: ");
       int num1 = kk.nextInt();
       int num2 = kk.nextInt();
       System.out.print("ENter your choice: ");
       int choice = kk.nextInt();
       switch (choice) {
        case 1:
            int sum = num1+num2;
            System.out.println("Sum: "+sum);
            break;
        case 2:
            int difference = num1-num2;
            System.out.println("Difference: "+difference);
            break;
        case 3:
            int product = num1*num2;
            System.out.println("Product: "+product);
            break;
        case 4:
            float division = num1/num2;
            System.out.println("Division: "+division); 
        default:
            System.out.println("Invalid Choice!");
            break;
       }
       kk.close();
    }
}
//boilerplate code