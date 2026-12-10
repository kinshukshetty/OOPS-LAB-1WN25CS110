import java.util.Scanner;

enum Result {
    PASS,
    FAIL,
    ABSENT
}

class stud {
    private String usn;
    private String name;
    private Integer marks; 
    private Result status;

    public stud(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;
        this.marks = rawMarks;
        this.status = evaluateResult();
    }

    private Result evaluateResult() {
        int score = this.marks;

        if (score == -1) {
            return Result.ABSENT;
        } else if (score >= 40) {
            return Result.PASS;
        } else {
            return Result.FAIL;
        }
    }

    public void displayResult() {
        int numericMarks = marks.intValue();

        System.out.println("\n--- Examination Result ---");
        System.out.println("USN     : " + usn);
        System.out.println("Name    : " + name);

        if (status == Result.ABSENT) {
            System.out.println("Marks   : N/A (Recorded as " + numericMarks + ")");
        } else {
            System.out.println("Marks   : " + numericMarks + " / 100");
        }

        System.out.println("Status  : " + status);
    }
}

public class OnlineExamResultSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = scanner.nextLine().trim();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Marks (0-100, or -1 for Absent): ");
        int inputMarks = scanner.nextInt();

        if (inputMarks < -1 || inputMarks > 100) {
            System.out.println("Invalid marks entered. Please enter a value between 0 and 100, or -1 for ABSENT.");
            scanner.close();
            return;
        }

        stud student = new stud(usn, name, inputMarks);
        student.displayResult();
        System.out.println("\n\nName: Kinshuk Shetty\nUSN: 1WN25CS110");
        scanner.close();
    }
}