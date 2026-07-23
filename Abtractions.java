public class Abtractions {
    public static void main(String[] args) {
        Horse h = new Horse();
        h.walk();
        h.eating();
        Chicken c = new Chicken();
        c.walk();
        c.eating();
    }
}
abstract class Animal{
    String color;
    void eating(){
        System.out.println("Animal eats");
    }
    abstract void walk();

    
}
class Horse extends Animal{
    void walk(){
        System.out.println("Walks on 4 feet");
    }
}
class Chicken extends Animal{
    void walk(){
        System.out.println("Walks on 2 legs");
    }
}
