
class Shape {

    void draw() {
        System.out.println("Drawing a Shape");
    }
}

class Circle extends Shape {

    // Overriding parent class method
    @Override
    void draw() {
        System.out.println("Drawing a Circle");
    }
}

public class Practical14b {
    public static void main(String[] args) {

        Shape obj1 = new Shape();
        obj1.draw();

        Circle obj2 = new Circle();
        obj2.draw();

        // Parent reference with child object
        Shape obj3 = new Circle();
        obj3.draw();
    }
}
