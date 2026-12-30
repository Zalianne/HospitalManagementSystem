public class Person {
    protected int id;
    private String name = "Unknown";
    private int age = 0;
    private static int idGenerator = 1;

    public Person() {
        this("Unknown", 0);
    }

    public Person(String name, int age) {
        id = idGenerator++;
        setName(name);
        setAge(age);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    public boolean setName(String name) {
        if (!isValidText(name)) return false;
        this.name = name.trim();
        return true;
    }

    public boolean setAge(int age) {
        if (age < 0 || age > 120) return false;
        this.age = age;
        return true;
    }

    private boolean isValidText(String text) {
        return text != null && !text.trim().isEmpty();
    }

    // package-private helper, used by Department
    String shortInfo() {
        return "#" + id + " " + name;
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}
