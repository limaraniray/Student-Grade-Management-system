import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    double marks1, marks2, marks3;

    Student(int rollNo, String name, double marks1, double marks2, double marks3) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    double getTotal() {
        return marks1 + marks2 + marks3;
    }

    double getAverage() {
        return getTotal() / 3.0;
    }

    String getGrade() {
        double average = getAverage();
        if (average >= 90) return "A+";
        if (average >= 80) return "A";
        if (average >= 70) return "B";
        if (average >= 60) return "C";
        if (average >= 40) return "D";
        return "F";
    }

    void display() {
        System.out.printf("%-8d %-20s %-8.2f %-8.2f %-8.2f %-9.2f %-9.2f %-5s%n",
                rollNo, name, marks1, marks2, marks3, getTotal(), getAverage(), getGrade());
    }
}

public class StudentGradeManagementSystem {
    private static final Scanner input = new Scanner(System.in);
    private static final ArrayList<Student> students = new ArrayList<>();

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readMarks(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double marks = Double.parseDouble(input.nextLine().trim());
                if (marks >= 0 && marks <= 100) return marks;
                System.out.println("Marks must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static Student findStudent(int rollNo) {
        for (Student student : students) {
            if (student.rollNo == rollNo) return student;
        }
        return null;
    }

    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        int rollNo = readInt("Enter roll number: ");
        if (findStudent(rollNo) != null) {
            System.out.println("A student with this roll number already exists.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = input.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        double m1 = readMarks("Enter marks in Subject 1 (0-100): ");
        double m2 = readMarks("Enter marks in Subject 2 (0-100): ");
        double m3 = readMarks("Enter marks in Subject 3 (0-100): ");

        students.add(new Student(rollNo, name, m1, m2, m3));
        System.out.println("Student record added successfully.");
    }

    private static void viewStudents() {
        System.out.println("\n--- Student Records ---");
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        printTableHeading();
        for (Student student : students) student.display();
    }

    private static void searchStudent() {
        System.out.println("\n--- Search Student ---");
        int rollNo = readInt("Enter roll number to search: ");
        Student student = findStudent(rollNo);
        if (student == null) {
            System.out.println("Student not found.");
        } else {
            printTableHeading();
            student.display();
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int rollNo = readInt("Enter roll number to update: ");
        Student student = findStudent(rollNo);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new name: ");
        String name = input.nextLine().trim();
        if (!name.isEmpty()) student.name = name;

        student.marks1 = readMarks("Enter new marks in Subject 1 (0-100): ");
        student.marks2 = readMarks("Enter new marks in Subject 2 (0-100): ");
        student.marks3 = readMarks("Enter new marks in Subject 3 (0-100): ");
        System.out.println("Student record updated successfully.");
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int rollNo = readInt("Enter roll number to delete: ");
        Student student = findStudent(rollNo);
        if (student == null) {
            System.out.println("Student not found.");
        } else {
            students.remove(student);
            System.out.println("Student record deleted successfully.");
        }
    }

    private static void printTableHeading() {
        System.out.printf("%-8s %-20s %-8s %-8s %-8s %-9s %-9s %-5s%n",
                "Roll No", "Name", "Sub 1", "Sub 2", "Sub 3", "Total", "Average", "Grade");
        System.out.println("----------------------------------------------------------------------------------------------");
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n====================================");
            System.out.println("     STUDENT GRADE MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6: System.out.println("Thank you for using the system."); break;
                default: System.out.println("Invalid choice. Please select 1 to 6.");
            }
        } while (choice != 6);

        input.close();
    }
}
