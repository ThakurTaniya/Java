public class Practical11 {
    public static void main(String[] args) {
        Student s = new Student(20);
        s.display();
    }
}

class Student {
    int age;

    Student(int age) {
        age = age;
    }

    void display() {
        System.out.println("Age: " + age);
    }
}