public class AtoPowerB {
    public static int power(int a,int b){
        if(b==1){
            return a;
        }
        int power = a * power(a,b-1);
        return power;
    }
    public static void main(String[] args) {
        System.out.println(power(4, 3));
    }
}
