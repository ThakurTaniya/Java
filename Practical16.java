
interface Student {
    void displayStudent();
}

interface Sports {
    void displaySports();
}

class College implements Student, Sports {

    public void displayStudent() {
        System.out.println("Student Name: Taniya");
        System.out.println("Roll Number: 101");
    }

    public void displaySports() {
        System.out.println("Sport: Basketball");
    }
}

public class Practical16 {
    public static void main(String[] args) {

        College c = new College();

        c.displayStudent();
        c.displaySports();
    }
}
