import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        Patient[] patients = {
                new Patient("Aliya Serik", 25, "Flu", 5000),
                new Patient("Daniyar Omar", 40, "Migraine", 0),
                new Patient()
        };
        patients[2].setName("Madina Kairat");
        patients[2].setAge(31);
        patients[2].setDiagnosis("Allergy");

        Doctor[] doctors = {
                new Doctor("Arman Bekov", 45, "Therapist", 500000),
                new Doctor("Dana Nurlan", 38, "Neurologist", 550000),
                new Doctor()
        };
        doctors[2].setName("Timur Aset");
        doctors[2].setAge(50);
        doctors[2].setSpecialization("Allergist");
        doctors[2].setSalary(520000);

        Department[] departments = {
                new Department("General Medicine", new Doctor[]{doctors[0], doctors[2]}),
                new Department("Neurology", new Doctor[]{doctors[1]})
        };

        Appointment[] appointments = {
                new Appointment(patients[0], doctors[0], "2027-01-11", "09:00", "101"),
                new Appointment(patients[1], doctors[1], "2027-01-11", "10:30", "205"),
                new Appointment(patients[2], doctors[2], "2027-01-12", "14:00", "103")
        };

        // one common reference type, different overridden methods
        Person[] people = {patients[0], patients[1], patients[2], doctors[0], doctors[1], doctors[2]};
        System.out.println("All people:");
        for (Person p : people) p.displayInfo();

        int choice = -1;
        while (choice != 0) {
            System.out.println();
            System.out.println("1 Patients  2 Doctors  3 Departments  4 Appointments  5 Find person");
            System.out.println("6 Add charge  7 Pay bill  8 Update specialization  0 Exit");
            System.out.print("Choice: ");
            choice = readInt();

            if (choice == 1) {
                for (Patient p : patients) p.displayInfo();
            } else if (choice == 2) {
                for (Doctor d : doctors) d.displayInfo();
            } else if (choice == 3) {
                for (Department d : departments) d.displayInfo();
            } else if (choice == 4) {
                for (Appointment a : appointments) a.displayInfo();
            } else if (choice == 5) {
                System.out.print("Person ID: ");
                Person person = findPerson(people, readInt());
                if (person == null) {
                    System.out.println("Error: person not found.");
                } else {
                    person.displayInfo();
                }
            } else if (choice == 6 || choice == 7) {
                System.out.print("Patient ID: ");
                Patient patient = findPatient(patients, readInt());
                if (patient == null) {
                    System.out.println("Error: patient not found.");
                } else {
                    System.out.print("Amount: ");
                    double amount = readDouble();
                    boolean success;
                    if (choice == 6) {
                        success = patient.addCharge(amount);
                    } else {
                        success = patient.payBill(amount);
                    }
                    if (success) {
                        System.out.println("Success. Balance: " + patient.getOutstandingBalance());
                    } else {
                        System.out.println("Error: operation rejected.");
                    }
                }
            } else if (choice == 8) {
                System.out.print("Doctor ID: ");
                Doctor doctor = findDoctor(doctors, readInt());
                if (doctor == null) {
                    System.out.println("Error: doctor not found.");
                } else {
                    System.out.print("New specialization: ");
                    if (doctor.setSpecialization(readText())) {
                        System.out.println("Success: specialization updated.");
                    } else {
                        System.out.println("Error: blank value.");
                    }
                }
            } else if (choice == 0) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Error: invalid menu option.");
            }
        }
    }

    private static Person findPerson(Person[] people, int id) {
        for (Person p : people) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    private static Patient findPatient(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    private static Doctor findDoctor(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) return d;
        }
        return null;
    }

    private static String readText() {
        if (input.hasNextLine()) {
            return input.nextLine();
        }
        return "";
    }

    // returns -1 for wrong input, 0 (Exit) if there is no more input
    private static int readInt() {
        if (!input.hasNext()) return 0;
        int value = -1;
        if (input.hasNextInt()) {
            value = input.nextInt();
        }
        readText(); // skip the rest of the line
        return value;
    }

    private static double readDouble() {
        double value = -1;
        if (input.hasNextDouble()) {
            value = input.nextDouble();
        }
        readText();
        return value;
    }
}
