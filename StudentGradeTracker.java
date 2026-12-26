import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private ArrayList<Double> grades;

    public Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Double> getGrades() {
        return grades;
    }

    public void addGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
        } else {
            System.out.println("Invalid grade! Please enter a value between 0 and 100.");
        }
    }

    public double getAverage() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        return sum / grades.size();
    }

    public double getHighest() {
        if (grades.isEmpty()) return 0.0;
        double max = grades.get(0);
        for (double g : grades) {
            if (g > max) max = g;
        }
        return max;
    }

    public double getLowest() {
        if (grades.isEmpty()) return 0.0;
        double min = grades.get(0);
        for (double g : grades) {
            if (g < min) min = g;
        }
        return min;
    }

    public String getLetterGrade() {
        double avg = getAverage();
        if (avg >= 90) return "A";
        if (avg >= 80) return "B";
        if (avg >= 70) return "C";
        if (avg >= 60) return "D";
        return "F";
    }
}

public class StudentGradeTracker {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("=== Student Grade Tracker ===");

        while (running) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Add Grade to Student");
            System.out.println("3. Display Summary Report");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addGradeToStudent();
                case 3 -> displaySummaryReport();
                case 4 -> {
                    running = false;
                    System.out.println("Exiting Student Grade Tracker. Goodbye!");
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        students.add(new Student(name));
        System.out.println("Student '" + name + "' added successfully.");
    }

    private static void addGradeToStudent() {
        if (students.isEmpty()) {
            System.out.println("No students available. Please add a student first.");
            return;
        }
        System.out.println("Select a student:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getName());
        }
        System.out.print("Enter student number: ");
        int index = scanner.nextInt() - 1;
        scanner.nextLine();

        if (index < 0 || index >= students.size()) {
            System.out.println("Invalid student selection.");
            return;
        }

        System.out.print("Enter grade (0-100): ");
        double grade = scanner.nextDouble();
        scanner.nextLine();
        students.get(index).addGrade(grade);
        System.out.println("Grade added for " + students.get(index).getName() + ".");
    }

    private static void displaySummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }

        System.out.println("\n==================== SUMMARY REPORT ====================");
        System.out.printf("%-20s %-10s %-10s %-10s %-8s%n", "Student Name", "Average", "Highest", "Lowest", "Grade");
        System.out.println("--------------------------------------------------------");

        double totalAverage = 0;
        double classHighest = Double.MIN_VALUE;
        double classLowest = Double.MAX_VALUE;
        int gradedStudents = 0;

        for (Student s : students) {
            if (!s.getGrades().isEmpty()) {
                double avg = s.getAverage();
                double high = s.getHighest();
                double low = s.getLowest();
                System.out.printf("%-20s %-10.2f %-10.2f %-10.2f %-8s%n",
                        s.getName(), avg, high, low, s.getLetterGrade());

                totalAverage += avg;
                if (high > classHighest) classHighest = high;
                if (low < classLowest) classLowest = low;
                gradedStudents++;
            } else {
                System.out.printf("%-20s %-10s%n", s.getName(), "No grades yet");
            }
        }

        System.out.println("--------------------------------------------------------");
        if (gradedStudents > 0) {
            System.out.printf("Class Average: %.2f | Class Highest: %.2f | Class Lowest: %.2f%n",
                    totalAverage / gradedStudents, classHighest, classLowest);
        }
        System.out.println("========================================================");
    }
}
