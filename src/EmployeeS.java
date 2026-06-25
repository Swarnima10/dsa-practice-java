import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class EmployeeS {
    // CRITICAL: Always declare serialVersionUID explicitly
    // If you don't, JVM generates one — any class change will break deserialization
    private static final long serialVersionUID = 1L;
 
    private String name;
    private int    age;
    private double salary;
 
    // transient: field is NOT serialized (e.g. passwords, temp data)
    private transient String password;
 
    // static fields are NOT serialized (belong to class, not object)
    private static String company = "Amex";
 
    public EmployeeS(String name, int age, double salary, String password) {
        this.name = name; this.age = age;
        this.salary = salary; this.password = password;
    }
 
    // Custom serialization (optional — override for encryption, validation)
    private void writeObject(ObjectOutputStream oos) throws IOException {
        oos.defaultWriteObject();  // serialize non-transient fields
        // Could encrypt salary here before writing
        oos.writeDouble(salary * 1.1);  // write bonus-adjusted salary
    }
 
    private void readObject(ObjectInputStream ois)
            throws IOException, ClassNotFoundException {
        ois.defaultReadObject();  // deserialize non-transient fields
        // Post-deserialization validation
        if (salary < 0) throw new InvalidObjectException("Negative salary!");
    }
 
    public String toString() {
        return name + " | " + age + " | " + salary + " | pwd=" + password;
    }
}
 
// ── Serialize and Deserialize ─────────────────────────────
class SerializationDemo {
    public static void main(String[] args) throws Exception {
        EmployeeS emp = new EmployeeS("Alice", 30, 90000, "secret123");
 
        // Serialize to file
        try (ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream("emp.ser"))) {
            oos.writeObject(emp); 
            System.out.println("Serialized: " + emp);
        }
 
        // Deserialize from file
        try (ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream("emp.ser"))) {
            Employee deserialized = (Employee) ois.readObject();
            System.out.println("Deserialized: " + deserialized);
            // password will be null (transient not serialized)
        }
        
        //TC:O(n)
        //SC:O(n)
    }
}



