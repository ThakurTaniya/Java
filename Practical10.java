// Question: Create a Student class with name, roll number and marks. Create three objects and display the student with the highest marks.



class Student {

    // Data members
    String name;
    int rollNumber;
    double marks;

    // Method to display student details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }
}

public class Practical10 {

    public static void main(String[] args) {

        // Creating three objects
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        // Assigning values to objects
        s1.name = "Taniya";
        s1.rollNumber = 101;
        s1.marks = 95;

        s2.name = "Priya";
        s2.rollNumber = 102;
        s2.marks = 92;

        s3.name = "Rahul";
        s3.rollNumber = 103;
        s3.marks = 78;

        // Finding highest marks
        Student highest = s1;

        if (s2.marks > highest.marks) {
            highest = s2;
        }

        if (s3.marks > highest.marks) {
            highest = s3;
        }

        // Display result
        System.out.println("Student with Highest Marks:");
        highest.display();
    }
}
