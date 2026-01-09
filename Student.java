package mini2Projecthcl;
import java.util.*;

class Student {
    int eno;
    String name;
    String branch;
    int sem;
    double percentage;

    public Student(int eno, String name, String branch, int sem, double percentage) {
        this.eno = eno;
        this.name = name;
        this.branch = branch;
        this.sem = sem;
        this.percentage = percentage;
    }

    @Override
    public String toString() {
        return eno + " | " + name + " | " + branch + " | " + sem + " | " + percentage;
    }
}

public class StudentManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        // --- LOGIN ---
        if (!login()) {
            System.out.println("Login failed! Exiting...");
            return;
        }

        int choice;
        do {
            showMenu();
            System.out.print("Enter your choice: ");
            choice = getIntInput();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> displayAll();
                case 3 -> searchByEno();
                case 4 -> updateBranch();
                case 5 -> deleteByEno();
                case 6 -> displaySorted();
                case 7 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);
    }

    // ---------- LOGIN ----------
    static boolean login() {
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();
        return username.equals("admin") && password.equals("admin123");
    }

    // ---------- MENU ----------
    static void showMenu() {
        System.out.println("\n--- Student Management ---");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student by Eno");
        System.out.println("4. Update Student Branch");
        System.out.println("5. Delete Student by Eno");
        System.out.println("6. Display Sorted Students");
        System.out.println("7. Exit");
    }

    // ---------- ADD STUDENT ----------
    static void addStudent() {
        try {
            System.out.print("Enter Eno: ");
            int eno = getIntInput();

            for (Student s : students) {
                if (s.eno == eno) throw new Exception("Error: Eno must be unique!");
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Branch: ");
            String branch = sc.nextLine();
            if (branch.isEmpty()) throw new Exception("Branch cannot be empty!");

            System.out.print("Enter Semester: ");
            int sem = getIntInput();
            if (sem <= 0) throw new Exception("Semester cannot be empty or negative!");

            System.out.print("Enter Percentage: ");
            double per = getDoubleInput();
            if (per < 0) throw new Exception("Percentage must be positive!");

            students.add(new Student(eno, name, branch, sem, per));
            System.out.println("Student added successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // ---------- DISPLAY ALL ----------
    static void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\nEno | Name | Branch | Sem | Percentage");
        for (Student s : students) System.out.println(s);
    }

    // ---------- SEARCH BY ENO ----------
    static void searchByEno() {
        System.out.print("Enter Eno to search: ");
        int eno = getIntInput();
        for (Student s : students) {
            if (s.eno == eno) {
                System.out.println("Found: " + s);
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // ---------- UPDATE BRANCH ----------
    static void updateBranch() {
        System.out.print("Enter Eno to update branch: ");
        int eno = getIntInput();
        for (Student s : students) {
            if (s.eno == eno) {
                System.out.print("Enter new Branch: ");
                String newBranch = sc.nextLine();
                if (newBranch.isEmpty()) {
                    System.out.println("Branch cannot be empty!");
                    return;
                }
                s.branch = newBranch;
                System.out.println("Branch updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // ---------- DELETE BY ENO ----------
    static void deleteByEno() {
        System.out.print("Enter Eno to delete: ");
        int eno = getIntInput();
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.eno == eno) {
                it.remove();
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // ---------- DISPLAY SORTED ----------
    static void displaySorted() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }
        students.sort(Comparator.comparingDouble(s -> s.percentage));
        System.out.println("\n--- Students Sorted by Percentage ---");
        for (Student s : students) System.out.println(s);
    }

    // ---------- SAFE INPUT METHODS ----------
    static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Invalid input! Enter an integer: ");
            }
        }
    }

    static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Invalid input! Enter a number: ");
            }
        }
    }
}
