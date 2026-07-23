import java.util.Scanner;

public class shortestPath {
    public static int shortestpath(String str){
        int x=0,y=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i) == 'N'){
                y++;
            }else if(str.charAt(i) == 'E'){
                x++;
            }else if(str.charAt(i) == 'W'){
                x--;
            }else if(str.charAt(i) == 'S'){
                y--;
            }
        }
        int sp = (int)Math.sqrt(Math.pow(x, 2)+Math.pow(y, 2));
        return sp;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String: ");
        String str = sc.nextLine();
        System.out.println(shortestpath(str));
        sc.close();
    }
}
