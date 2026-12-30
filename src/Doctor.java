public class Doctor extends Person {
    private String specialization = "Not assigned";
    private double salary = 0;

    public Doctor() {
        super();
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        setSpecialization(specialization);
        setSalary(salary);
    }

    public String getSpecialization() { return specialization; }
    public double getSalary() { return salary; }

    public boolean setSpecialization(String specialization) {
        if (specialization == null || specialization.trim().isEmpty()) return false;
        this.specialization = specialization.trim();
        return true;
    }

    public boolean setSalary(double salary) {
        if (!isValidMoney(salary)) return false;
        this.salary = salary;
        return true;
    }

    private boolean isValidMoney(double value) {
        return Double.isFinite(value) && value >= 0;
    }

    @Override
    public void displayInfo() {
        System.out.println("[Doctor] " + toString());
    }

    @Override
    public String toString() {
        return super.toString() + ", Specialization: " + specialization + ", Salary: " + salary
                + ", Badge: D-" + id;
    }
}
