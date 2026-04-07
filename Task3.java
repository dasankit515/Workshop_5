package wsp5;


interface Animal {
    void eat();
    void walk();
}


interface Printable {
    void display();
}


interface LivingBeing {
    void specialFeature();
}

class Cow implements Animal, Printable {

    public void eat() {
        System.out.println("Cow eats grass");
    }

    public void walk() {
        System.out.println("Cow walks on 4 legs");
    }

    public void display() {
        System.out.println("This is a Cow");
    }
}


public class Task3 {
    public static void main(String[] args) {
        Cow c = new Cow();
        c.eat();
        c.walk();
        c.display();
    }
}