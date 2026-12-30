public class Appointment {
    private Patient patient; // association
    private Doctor doctor;   // association
    private final AppointmentDetails details; // composition

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public void displayInfo() {
        System.out.println("Appointment (" + details + ")");
        if (patient != null) patient.displayInfo();
        if (doctor != null) doctor.displayInfo();
    }
}
