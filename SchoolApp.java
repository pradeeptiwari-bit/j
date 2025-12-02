
import java.util.InputMismatchException;
import java.util.Scanner;

public class SchoolApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[10];  

        System.out.println("=== Enter details for 10 students ===");

        for (int i = 0; i < students.length; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            int age = 0;
            while (true) {
                try {
                    System.out.print("Enter age (number): ");
                    age = sc.nextInt();

                    if (age <= 0 || age > 120) {
                        throw new IllegalArgumentException("Age must be between 1 and 120.");
                    }
                    sc.nextLine(); 
                    break;         
                } catch (InputMismatchException e) {
                    System.out.println("Error: Please enter a valid integer for age.");
                    sc.nextLine();  
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }

            System.out.print("Enter address: ");
            String address = sc.nextLine();

            System.out.print("Enter date of birth (e.g. 2005-10-21): ");
            String dob = sc.nextLine();

            System.out.print("Enter email: ");
            String email = sc.nextLine();

            students[i] = new Student(name, age, address, dob, email);
        }

        sc.close();

        System.out.println("\n=== Student Details Entered ===");
        for (Student s : students) {
            s.display();
        }
    }
}
