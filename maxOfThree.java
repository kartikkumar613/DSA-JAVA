import java.util.*;
public class maxOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the three numbers: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();
        int maxNum;
        if (num1>num2 && num1>num3) {
            maxNum = num1;
        }
        else if (num2>num3){
            maxNum = num2;
        }
        else {
            maxNum = num3;
        }
        System.out.println("MAX of 3 numbers is "+maxNum);
        sc.close();
    }
}
