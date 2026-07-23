public class Interfaces {

    public static void main(String[] args) {
        Qween q = new Qween();
        q.move();
    }
}
interface Chessplayer{
    void move();
}
class Qween implements Chessplayer{
    public void move(){
        System.out.println("up,down,left,right,diagonal-(in all directions)");
    }
}
class Rook implements Chessplayer{
    public void move(){
        System.out.println("up,down,left,right");
    }
}
