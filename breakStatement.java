import java.util.Scanner;

public class breakStatement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=1;
        while(n>0){
            System.out.print("Enter the number:");
            int n1 = sc.nextInt();
            if(n1%10==0){
                break;
            }

        }
        System.out.println("Exiting the loop");
        sc.close();
    }
}
