import java.util.Scanner;

public class palindrom {
    public static void checkPalindrome(String str){
        for(int i=0;i<str.length()/2;i++){
            if(str.charAt(i) == str.charAt(str.length()-1-i)){
                System.out.println("The word is a palindrome.");
            }
        }
        System.out.println("The word is not a palindrome.");
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String  str = sc.nextLine();
        checkPalindrome(str);
        sc.close();
    }
    
}