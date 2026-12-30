public class Department {
    private String name;
    private Doctor[] doctors; // aggregation: doctors are created outside

    public Department(String name, Doctor[] doctors) {
        this.name = name;
        this.doctors = doctors;
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor d : doctors) {
            System.out.println("  " + d.shortInfo() + " - " + d.getSpecialization());
        }
    }
}
