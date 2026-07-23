import java.util.Scanner;

public class ATMsystem {

    public static void main(String[] args) {
        int bal = 10000;
        String pin = "1107";
        String pn;
        System.out.println("  --ATM MENU--\n" + "1.Cash Withdrawal\n" + "2.Check Balance\n" + "3.Change the PIN.\n"
                + "4.Cancel" + "\n");
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        while (choice != 4) {
            System.out.print("Enter the choice:");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter the amount to withdraw:");
                    int amnt = sc.nextInt();
                    if (amnt <= bal) {
                        System.out.print("Enter your PIN:");
                        pn = sc.next();
                        if (pn.equals(pin)) {
                            bal = bal - amnt;
                            System.out.println("Money Withdrawn,collect your money:" + amnt);
                        } else {
                            System.out.println("Wrong pin entered.");
                        }
                    } else {
                        System.out.println("Money cant withdrawn,insufficient balance.");
                    }

                    break;
                case 2:
                    System.out.print("Enter your PIN:");
                    pn = sc.next();
                    if (pn.equals(pin)) {
                        System.out.println("Available Balance:" + bal);
                    }
                    break;
                case 3:

                    System.out.print("Enter old PIN: ");
                    String oldPin = sc.next();

                    if (oldPin.equals(pin)) {
                        System.out.print("Enter new PIN: ");
                        pin = sc.next();
                        System.out.println("PIN changed successfully.");
                    } else {
                        System.out.println("Wrong old PIN.");
                    }
                    break;

                case 4:
                    System.out.println("Cancelling the Transaction....");
                    break;
                default:
                    break;
            }
        }
        sc.close();
    }
}