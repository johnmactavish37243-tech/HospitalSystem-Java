import java.sql.*; // Import JDBC

// JDBC Example (CRUD)
public class AppointmentDAO { // Define DAO
    private Connection conn; // JDBC connection

    public AppointmentDAO(Connection conn) { // Constructor
        this.conn = conn; // Assign connection
    }

    public void createAppointment(int id, int patientId, int doctorId, java.sql.Date date) throws SQLException { // Create
        PreparedStatement stmt = conn.prepareStatement("INSERT INTO appointments VALUES (?, ?, ?, ?)"); // SQL insert
        stmt.setInt(1, id); // Set ID
        stmt.setInt(2, patientId); // Set patient ID
        stmt.setInt(3, doctorId); // Set doctor ID
        stmt.setDate(4, date); // Set date
        stmt.executeUpdate(); // Execute
        System.out.println("Appointment created in DB."); // Print confirmation
    }

    public void readAppointments() throws SQLException { // Read
        Statement stmt = conn.createStatement(); // Create statement
        ResultSet rs = stmt.executeQuery("SELECT * FROM appointments"); // Execute query
        while (rs.next()) { // Loop results
            System.out.println("ID: " + rs.getInt("id") + // Print ID
                               ", PatientID: " + rs.getInt("patientId") + // Print patient ID
                               ", DoctorID: " + rs.getInt("doctorId") + // Print doctor ID
                               ", Date: " + rs.getDate("date")); // Print date
        }
    }

    public void updateAppointment(int id, java.sql.Date newDate) throws SQLException { // Update
        PreparedStatement stmt = conn.prepareStatement("UPDATE appointments SET date=? WHERE id=?"); // SQL update
        stmt.setDate(1, newDate); // Set new date
        stmt.setInt(2, id); // Set ID
        stmt.executeUpdate(); // Execute
        System.out.println("Appointment updated in DB."); // Print confirmation
    }

    public void deleteAppointment(int id) throws SQLException { // Delete
        PreparedStatement stmt = conn.prepareStatement("DELETE FROM appointments WHERE id=?"); // SQL delete
        stmt.setInt(1, id); // Set ID
        stmt.executeUpdate(); // Execute
        System.out.println("Appointment deleted from DB."); // Print confirmation
    }
}