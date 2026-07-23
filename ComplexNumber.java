import java.util.Scanner;

public class ComplexNumber {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter the real part of 1st complex number:");
       int real1 = sc.nextInt();
        System.out.print("Enter the imaginary part of 1st complex number:");
        int img1 = sc.nextInt();
        System.out.print("Enter the real part of 2nd complex number:");
        int real2 = sc.nextInt();
        System.out.print("Enter the imaginary part of 2nd complex number:");
        int img2 = sc.nextInt();
        Complex c = new Complex(real1,img1,real2,img2);
        c.sum(real1, img1, real2, img2);
        c.diff(real1, img1, real2, img2);
        sc.close();
    }
}
class Complex{
    int real1;
    int imaginary1;
    int real2;
    int imaginary2;
    Complex(int real1,int imaginary1,int real2,int imaginary2){
        this.real1 = real1;
        this.imaginary1 = imaginary1;
        this.real2 = real2;
        this.imaginary2 = imaginary2;
    }
    public void sum(int r1,int img1,int r2,int img2 ){
        int sumReal = r1 + r2;
        int sumImg = img1 + img2;
        System.out.println("Sum of two complex numbers are: "+sumReal+ "+" +sumImg+"i");
    }
    public void diff(int r1,int img1,int r2,int img2 ){
        int diffReal = r1 - r2;
        int diffImg = img1 - img2;
        System.out.println("difference of two complex numbers are: "+diffReal+ "+" +diffImg+"i");
}
}