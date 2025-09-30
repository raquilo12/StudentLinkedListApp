// Student.java
public class Student {
    private final String name;
    private final String address;
    private final double gpa;

    public Student(String name, String address, double gpa) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be empty.");
        if (address == null || address.isBlank()) throw new IllegalArgumentException("Address cannot be empty.");
        if (Double.isNaN(gpa) || gpa < 0.0 || gpa > 4.0) throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
        this.name = name.trim();
        this.address = address.trim();
        this.gpa = gpa;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public double getGpa() { return gpa; }

    @Override
    public String toString() {
        return String.format("Student{name='%s', address='%s', gpa=%.2f}", name, address, gpa);
    }
}
