import java.util.Scanner;

public class binaryToDecimal {
    public static void binToDec(int binNum){
        int index = 0;
        int decNum = 0;
        while(binNum > 0){
            int lastDigit = binNum%10;
            decNum = decNum + (lastDigit*(int)Math.pow(2,index));
            binNum = binNum/10;
            index++;
        }
        System.out.println(decNum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the binary number: ");
        int n = sc.nextInt();
        binToDec(n);
        sc.close();
    }
}