import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    private T1 patientID;
    private T2 doctorAssigned;

    public void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    public void displayRecord() {
        System.out.println("Patient ID      : " + patientID);
        System.out.println("Doctor Assigned : " + doctorAssigned);
        System.out.println("------------------------------------");
    }
}

public class HospitalPatientRecordSystem {
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        try {
            PatientRecord<String, String> alphanumericRecord = new PatientRecord<>();

            System.out.println("=== Enter Alphanumeric Patient Details ===");
            System.out.print("Enter Alphanumeric Patient ID: ");
            String alphaID = reader.readLine();

            System.out.print("Enter Assigned Doctor Name: ");
            String doctor1 = reader.readLine();

            alphanumericRecord.addRecord(alphaID, doctor1);

            PatientRecord<String, String> numericStringRecord = new PatientRecord<>();

            System.out.println("\n=== Enter Numeric Patient Details ===");
            System.out.print("Enter Numeric Patient ID: ");
            String numericID = reader.readLine();

            System.out.print("Enter Assigned Doctor Name: ");
            String doctor2 = reader.readLine();

            numericStringRecord.addRecord(numericID, doctor2);

            System.out.println("\n====================================");
            System.out.println("       HOSPITAL PATIENT RECORDS     ");
            System.out.println("====================================");
           
            System.out.println("Record 1 (Alphanumeric ID):");
            alphanumericRecord.displayRecord();

            System.out.println("Record 2 (Numeric ID as String):");
            numericStringRecord.displayRecord();
            System.out.println("\n\nName: Kinshuk Shetty\nUSN: 1WN25CS110");


        } catch (IOException e) {
            System.out.println("Error reading input: " + e.getMessage());
        } finally {
            try {
                reader.close();
            } catch (IOException e) {
                System.out.println("Error closing BufferedReader: " + e.getMessage());
            }
        }
    }
}

