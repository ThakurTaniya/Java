
class Area {

    // Area of square
    void calculateArea(int side) {
        System.out.println("Area of Square: " + (side * side));
    }

    // Area of rectangle
    void calculateArea(int length, int breadth) {
        System.out.println("Area of Rectangle: " + (length * breadth));
    }

    // Area of circle
    void calculateArea(double radius) {
        System.out.println("Area of Circle: " + (3.14 * radius * radius));
    }
}

public class Practical14a {
    public static void main(String[] args) {

        Area obj = new Area();

        obj.calculateArea(5);
        obj.calculateArea(4, 6);
        obj.calculateArea(3.0);
    }
}
