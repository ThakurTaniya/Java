// Question: Repeatedly ask the user for a password until the correct password is entered.

import java.util.Scanner;

public class Practical9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int correctPassword = 12345;
        int password =0 ;

        while (password!=(correctPassword)) {

            System.out.print("Enter password: ");
            password = sc.nextInt();

            if (password!=(correctPassword)) {
                System.out.println("Incorrect password! Try again.");
            }
        }

        System.out.println("Correct password! Access granted.");

        sc.close();
    }
}
