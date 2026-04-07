package wsp5;

abstract class Vehicle {
    abstract void wheel();  // abstract method

    void door() {
        System.out.println("Vehicle has doors");
        System.out.println("Vehicle has wheels");
    }
}

class Bus extends Vehicle {
    void wheel() {
        System.out.println("Bus has 6 wheels");
    }
}

public class Task2 {
    public static void main(String[] args) {
        Bus b = new Bus();
        b.wheel();
        b.door();
    }
}