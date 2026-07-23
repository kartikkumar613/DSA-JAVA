public class Oop {
    public static void main(String[] args) {
        Pen p1 = new Pen();
        p1.setColor("Blue");
        p1.setTip(5);
        System.out.println(p1.color);
        System.out.println(p1.tip);
        BankAccount myacc = new BankAccount();
        myacc.username = "Kartik Kumar";
        myacc.setPassword("Kartik@007");
        myacc.getPassword();
        System.out.println(myacc.username);
        System.out.println(myacc.getPassword());
    }
}
class BankAccount{
    public String username;
    private String password;
    void setPassword(String pw){
        password = pw;
    }
    String getPassword(){
        return this.password;
    }
}


class Pen{
    String color;
    int tip;

    void setColor(String newColor){
        color = newColor;
    }
    void setTip(int newTip){
        tip = newTip;
    }
}
