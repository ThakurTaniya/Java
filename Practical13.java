
class Student {
    public int a = 10;
    private int b = 20;
    protected int c = 30;
    int d = 40;  // Default modifier
}

public class Practical13 {
    public static void main(String[] args) {

        Student s = new Student();

        System.out.println("Public variable: " + s.a);

        // Private variable cannot be accessed directly
        // System.out.println("Private variable: " + s.b);

        System.out.println("Protected variable: " + s.c);

        System.out.println("Default variable: " + s.d);
    }
}

