package wsp5;

interface LivingBeing1 {
    void specialFeature();
}

class Fish implements LivingBeing1 {
    public void specialFeature() {
        System.out.println("Fish can swim");
    }
}

class Bird implements LivingBeing1 {
    public void specialFeature() {
        System.out.println("Bird can fly");
    }
}

public class Task4 {
    public static void main(String[] args) {
        Fish f = new Fish();
        Bird b = new Bird();

        f.specialFeature();
        b.specialFeature();
    }
}