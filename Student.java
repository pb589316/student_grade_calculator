import java.util.ArrayList;

public class Student {

    private int studentId;
    private String name;
    private ArrayList<Integer> grades;

    public Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        grades = new ArrayList<>();
    }

    public void addGrade(int grade) {
        grades.add(grade);
    }

    public double calculateAverage() {

        int total = 0;

        for (int g : grades) {
            total = total + g;
        }

        return (double) total / grades.size();
    }

    public boolean isPassed() {
        return calculateAverage() >= 40;
    }

    public void displayGrades() {
        System.out.println("Grades of " + name + ": " + grades);
    }

    public String getName() {
        return name;
    }

    public int getStudentId() {
        return studentId;
    }

    public ArrayList<Integer> getGrades() {
        return grades;
    }
}