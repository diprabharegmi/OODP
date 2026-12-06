package Workshop;

public class Rectangle {

    double width;
    double height;

    Rectangle(double w, double h) {
        width = w;
        height = h;
    }

    @Override
    public String toString() {
        return "Width: " + width + ", Height: " + height;
    }

    public static void main(String[] args) {

        Rectangle rectangle = new Rectangle(10, 5);

        System.out.println(rectangle);
    }
}


