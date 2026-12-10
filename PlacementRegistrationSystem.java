import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Student {
    private String usn;
    private String name;
    private String branch;
    private double cgpa;

    public Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String getUsn() {
        return usn;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public double getCgpa() {
        return cgpa;
    }

    @Override
    public String toString() {
        return String.format("USN: %-12s | Name: %-20s | Branch: %-6s | CGPA: %.2f",
                usn, name, branch, cgpa);
    }
}

public class PlacementRegistrationSystem {
    private final List<Student> studentList = new ArrayList<>();
    private final Map<String, Student> studentMap = new HashMap<>();

    public boolean registerStudent(String usn, String name, String branch, double cgpa) {
        String normalizedUsn = usn.trim().toUpperCase();
        if (studentMap.containsKey(normalizedUsn)) {
            return false;
        }
        Student student = new Student(normalizedUsn, name.trim(), branch.trim().toUpperCase(), cgpa);
        studentList.add(student);
        studentMap.put(normalizedUsn, student);
        return true;
    }

    public Student searchByUsn(String usn) {
        if (usn == null) {
            return null;
        }
        return studentMap.get(usn.trim().toUpperCase());
    }

    public boolean removeByUsn(String usn) {
        if (usn == null) {
            return false;
        }
        String normalizedUsn = usn.trim().toUpperCase();
        Student removedFromMap = studentMap.remove(normalizedUsn);
        if (removedFromMap == null) {
            return false;
        }

        Iterator<Student> iterator = studentList.iterator();
        while (iterator.hasNext()) {
            Student current = iterator.next();
            if (current.getUsn().equals(normalizedUsn)) {
                iterator.remove();
                break;
            }
        }
        return true;
    }

    public void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("\nNo students registered for placements yet.");
            return;
        }

        System.out.println("\n--- Registered Placement Students (" + studentList.size() + ") ---");
        Iterator<Student> iterator = studentList.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    public static void main(String[] args) {
        PlacementRegistrationSystem system = new PlacementRegistrationSystem();
        Scanner scanner = new Scanner(System.in);

        system.registerStudent("1BM22CS001", "Ananya Rao", "CSE", 9.15);
        system.registerStudent("1BM22IS014", "Rohan Kulkarni", "ISE", 8.60);
        system.registerStudent("1BM22EC029", "Meera Nair", "ECE", 8.92);

        while (true) {
            System.out.println("\n=== College Placement Registration System ===");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student by USN");
            System.out.println("4. Display All Registered Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); 
            } else {
                System.out.println("Invalid input. Please enter a number between 1 and 5.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter USN: ");
                    String usn = scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Branch (e.g., CSE, ISE, ECE): ");
                    String branch = scanner.nextLine();

                    System.out.print("Enter CGPA (0.0 - 10.0): ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid CGPA. Registration cancelled.");
                        scanner.nextLine();
                        break;
                    }
                    double cgpa = scanner.nextDouble();
                    scanner.nextLine();

                    if (cgpa < 0.0 || cgpa > 10.0) {
                        System.out.println("CGPA must be between 0.0 and 10.0.");
                        break;
                    }

                    if (system.registerStudent(usn, name, branch, cgpa)) {
                        System.out.println("Student registered successfully.");
                    } else {
                        System.out.println("A student with this USN is already registered.");
                    }
                }
                case 2 -> {
                    System.out.print("Enter USN to search: ");
                    String usn = scanner.nextLine();
                    Student found = system.searchByUsn(usn);
                    if (found != null) {
                        System.out.println("Record Found -> " + found);
                    } else {
                        System.out.println("No student found with USN: " + usn.trim().toUpperCase());
                    }
                }
                case 3 -> {
                    System.out.print("Enter USN to remove: ");
                    String usn = scanner.nextLine();
                    if (system.removeByUsn(usn)) {
                        System.out.println("Student record removed successfully.");
                    } else {
                        System.out.println("No matching student record found to remove.");
                    }
                }
                case 4 -> system.displayAllStudents();
                case 5 -> {
                    System.out.println("Exiting Placement Registration System. Goodbye!");
                    System.out.println("\n\nName: Kinshuk Shetty\nUSN: 1WN25CS110");
                    scanner.close();

                    return;
                }
                default -> System.out.println("Invalid choice. Please select an option from 1 to 5.");
            }
        }
    }
}