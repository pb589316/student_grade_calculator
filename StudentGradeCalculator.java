import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nEnter details for Student " + i);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            Student student = new Student(id, name);

            System.out.print("Enter number of subjects: ");
            int subjects = sc.nextInt();

            for (int j = 1; j <= subjects; j++) {
                System.out.print("Enter marks for subject " + j + ": ");
                int marks = sc.nextInt();
                student.addGrade(marks);
            }

            students.add(student);
        }

        System.out.println("\n===== STUDENT REPORT =====");

        double classTotal = 0;

        for (Student s : students) {

            System.out.println("\nStudent ID: " + s.getStudentId());
            System.out.println("Name: " + s.getName());

            s.displayGrades();

            double avg = s.calculateAverage();

            System.out.println("Average Marks: " + avg);

            if (s.isPassed()) {
                System.out.println("Result: PASS");
            } else {
                System.out.println("Result: FAIL");
            }

            classTotal = classTotal + avg;
        }

        double classAverage = classTotal / students.size();

        System.out.println("\nClass Average Marks: " + classAverage);

        sc.close();
    }
}