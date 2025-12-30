import java.util.ArrayList; // Import ArrayList
import java.util.Date; // Import Date class

// HospitalSystem implementing Schedulable
public class HospitalSystem implements Schedulable { // Define HospitalSystem
    private ArrayList<Appointment> appointments = new ArrayList<>(); // Store appointments

    @Override
    public void bookAppointment(Patient p, Doctor d, Date date) { // Implement booking
        try { // Try block
            if (d.isAvailable(date)) { // Check availability
                int id = appointments.size() + 1; // Generate ID
                Appointment a = new Appointment(id, p, d, date); // Create appointment
                appointments.add(a); // Add to list
                System.out.println("Appointment booked: " + a); // Print confirmation
            } else { // If not available
                throw new Exception("Doctor not available at this time."); // Throw exception
            }
        } catch (Exception e) { // Catch block
            System.out.println("Error: " + e.getMessage()); // Print error
        }
    }

    @Override
    public void cancelAppointment(int appointmentId) { // Implement cancel
        appointments.removeIf(a -> a.toString().contains("Appointment ID: " + appointmentId)); // Remove by ID
        System.out.println("Appointment " + appointmentId + " cancelled."); // Print cancellation
    }

    public void listAppointments() { // List all appointments
        for (Appointment a : appointments) { // Loop appointments
            System.out.println(a); // Print details
        }
    }
}