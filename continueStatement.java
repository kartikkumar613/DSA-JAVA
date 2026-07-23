import java.util.Scanner;



public class continueStatement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 1;
        while(n>0){
            System.out.print("Enter the number:");
            int num = sc.nextInt();
            
            if(num%10==0){
                continue;
            }
            System.out.println(+num);
        }
        sc.close();
    }
}
