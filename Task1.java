package wsp5;
abstract class Shape {
    abstract void calculateArea();
    abstract void calculatePerimeter();
}

class Quadrilateral extends Shape {
    double length;
    double breadth;

    // Constructor to initialize length and breadth
    Quadrilateral(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    void calculateArea() {
        double area = length * breadth;
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area: " + area);
    }

    @Override
    void calculatePerimeter() {
        double perimeter = 2 * (length + breadth);
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Perimeter: " + perimeter);
    }
}

public class Task1 {
    public static void main(String[] args) {
        Quadrilateral q = new Quadrilateral(10, 5);
        q.calculateArea();
        q.calculatePerimeter();
    }
}