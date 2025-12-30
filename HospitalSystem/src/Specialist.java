// Subclass Specialist
public class Specialist extends Doctor { // Specialist inherits Doctor
    private String field; // Specialist field

    public Specialist(int id, String name, String email, String specialization, String field) { // Constructor
        super(id, name, email, specialization); // Call Doctor constructor
        this.field = field; // Assign field
    }
}
