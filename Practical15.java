
class Person {
    void displayPerson() {
        System.out.println("Name: Taniya");
        System.out.println("Age: 19");
    }
}

// Single Inheritance
class Student extends Person {
    void displayStudent() {
        System.out.println("Roll Number: 101");
    }
}

// Multilevel Inheritance
class Result extends Student {
    void displayResult() {
        System.out.println("Marks: 85");
    }
}

// Hierarchical Inheritance
class Teacher extends Person {
    void displayTeacher() {
        System.out.println("Teacher ID: T101");
    }
}

public class Practical15 {
    public static void main(String[] args) {

        Student s = new Student();
        System.out.println("--- Student Details ---");
        s.displayPerson();
        s.displayStudent();

        Result r = new Result();
        System.out.println("\n--- Result Details ---");
        r.displayPerson();
        r.displayStudent();
        r.displayResult();

        Teacher t = new Teacher();
        System.out.println("\n--- Teacher Details ---");
        t.displayPerson();
        t.displayTeacher();
    }
}
