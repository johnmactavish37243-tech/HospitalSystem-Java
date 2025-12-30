import java.util.Date; // Import Date class

// Appointment class
public class Appointment { // Define Appointment
    private int appointmentId; // Appointment ID
    private Patient patient; // Patient object
    private Doctor doctor; // Doctor object
    private Date date; // Appointment date

    public Appointment(int appointmentId, Patient patient, Doctor doctor, Date date) { // Constructor
        this.appointmentId = appointmentId; // Assign ID
        this.patient = patient; // Assign patient
        this.doctor = doctor; // Assign doctor
        this.date = date; // Assign date
    }

    public String toString() { // Override toString
        return "Appointment ID: " + appointmentId + // Return ID
               ", Patient: " + patient.name + // Return patient name
               ", Doctor: " + doctor.name + // Return doctor name
               ", Date: " + date.toString(); // Return date
    }
}
