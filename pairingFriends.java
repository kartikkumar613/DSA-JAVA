public class pairingFriends {
    public static int friendPair(int n){
        if(n==1 || n==2){
            return n;
        }
        int fnm1 = friendPair(n-1);
        int fnm2 = (n-1)*friendPair(n-2);
        return fnm1 + fnm2;
    }
    public static void main(String[] args) {
        System.out.println(friendPair(3));
    }
}
