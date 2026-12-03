    import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static double readValidMark(Scanner sc, int subjectNumber) {
        while (true) {
            System.out.print("Enter marks for Subject " + subjectNumber + " (0-100): ");
            try {
                double mark = sc.nextDouble();
                if (mark >= 0 && mark <= 100) {
                    return mark;
                } else {
                    System.out.println("Invalid range: Marks must be between 0 and 100.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input: Please enter a numeric value.");
                sc.next(); // clear invalid token from buffer
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice;

        System.out.println("=== STUDENT MARKS MANAGER ===");

        do {
            System.out.print("\nEnter student name: ");
            String name = sc.nextLine().trim();
            while (name.isEmpty()) {
                System.out.print("Name cannot be empty. Enter student name: ");
                name = sc.nextLine().trim();
            }

            double[] marks = new double[3];
            for (int i = 0; i < 3; i++) {
                marks[i] = readValidMark(sc, i + 1);
            }
            sc.nextLine(); // consume trailing newline

            Student student = new Student(name, marks);
            student.displayReport();

            System.out.print("\nDo you want to enter another student? (yes/no): ");
            choice = sc.nextLine().trim().toLowerCase();

        } while (choice.equals("yes") || choice.equals("y"));

        System.out.println("Exiting Student Marks Manager. Goodbye!");
        sc.close();
    }
}