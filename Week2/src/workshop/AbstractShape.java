package workshop;

abstract class Shape {
    abstract double area();
}

class Circle extends Shape {

    double radius = 5;

    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {

    double length = 4;
    double width = 6;

    @Override
    double area() {
        return length * width;
    }
}

public class AbstractShape {
    public static void main(String[] args) {

        Circle circle = new Circle();
        Rectangle rectangle = new Rectangle();

        System.out.println("Area of Circle: " + circle.area());
        System.out.println("Area of Rectangle: " + rectangle.area());

    }
}