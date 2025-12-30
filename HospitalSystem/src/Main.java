import java.sql.*; // Import Date class
import java.util.Date; // Import JDBC

// Main class
public class Main { // Define Main
    public static void main(String[] args) {
        // OOP demo
        String patientName = "Muhammed Hafiz"; // Patient name
        System.out.println("Uppercase name: " + patientName.toUpperCase()); // Print uppercase

        Date today = new Date(); // Date object
        System.out.println("Today: " + today.toString()); // Print date

        Patient p1 = new Patient(1, "Muhammed Hafiz", "Muhammed@example.com"); // Create patient
        Doctor d1 = new Doctor(101, "Dr. Ali", "Ali@example.com", "Cardiology"); // Create doctor

        HospitalSystem hs = new HospitalSystem(); // Create system
        hs.bookAppointment(p1, d1, today); // Book appointment
        hs.listAppointments(); // List appointments

        for (int i = 1; i <= 3; i++) { // Loop 1 to 3
            int fine = i * 50; // Calculate fine
            System.out.println("Missed " + i + " appointments, fine = " + fine); // Print fine
        }

        // JDBC demo
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital database", "root", ""); // Connect to DB

            AppointmentDAO dao = new AppointmentDAO(conn); // Create DAO

            // Create appointment in DB
            dao.createAppointment(1, 1, 101, java.sql.Date.valueOf("2025-12-31"));

            // Read appointments from DB
            dao.readAppointments();

            // Update appointment date
            dao.updateAppointment(1, java.sql.Date.valueOf("2026-01-05"));

            // Delete appointment
            dao.deleteAppointment(1);

            conn.close(); // Close connection
        } catch (SQLException e) {
            e.printStackTrace(); // Print error if connection fails
        }
    }
}