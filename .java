import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public double getGrade() {
        return grade;
    }
}

public class StudentGradesManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("=== Student Grades Manager ===");
        System.out.println("Enter student data. Type 'done' when finished.");

        while (true) {
            System.out.print("Enter student name (or 'done' to finish): ");
            String name = scanner.nextLine();

            if (name.equalsIgnoreCase("done")) {
                break;
            }

            System.out.print("Enter grade for " + name + ": ");
            double grade;
            try {
                grade = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid grade. Try again.");
                continue;
            }

            students.add(new Student(name, grade));
        }

        if (students.isEmpty()) {
            System.out.println("No student data entered.");
            scanner.close();
            return;
        }

        // Calculate statistics
        double total = 0, highest = Double.MIN_VALUE, lowest = Double.MAX_VALUE;
        Student topStudent = null, lowStudent = null;

        for (Student s : students) {
            double g = s.getGrade();
            total += g;

            if (g > highest) {
                highest = g;
                topStudent = s;
            }

            if (g < lowest) {
                lowest = g;
                lowStudent = s;
            }
        }

        double average = total / students.size();

        // Display summary
        System.out.println("\n=== Summary Report ===");
        for (Student s : students) {
            System.out.println(s.getName() + ": " + s.getGrade());
        }

        System.out.println("\nTotal students: " + students.size());
        System.out.printf("Average grade: %.2f\n", average);
        System.out.println("Highest grade: " + topStudent.getName() + " (" + highest + ")");
        System.out.println("Lowest grade: " + lowStudent.getName() + " (" + lowest + ")");

        scanner.close();
    }