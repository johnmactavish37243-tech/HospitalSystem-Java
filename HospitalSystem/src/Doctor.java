import java.util.Date; // Import Date class

// Subclass Doctor
public class Doctor extends User { // Doctor inherits User
    protected String specialization; // Doctor specialization

    public Doctor(int id, String name, String email, String specialization) { // Constructor
        super(id, name, email); // Call superclass constructor
        this.specialization = specialization; // Assign specialization
    }

    public boolean isAvailable(Date date) { // Check availability
        return true; // Always available for demo
    }
}