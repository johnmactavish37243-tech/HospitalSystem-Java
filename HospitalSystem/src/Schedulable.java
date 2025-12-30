// Interface for scheduling appointments
import java.util.Date; // Import Date class

public interface Schedulable { // Define interface
    void bookAppointment(Patient p, Doctor d, Date date); // Method to book appointment
    void cancelAppointment(int appointmentId); // Method to cancel appointment
}