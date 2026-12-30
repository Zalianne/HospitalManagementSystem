public class Tests {
    static void check(String scenario, String input, Object expected, Object actual) {
        System.out.println((expected.equals(actual) ? "PASS" : "FAIL") + " | " + scenario + " | input: " + input
                + " | expected: " + expected + " | actual: " + actual);
    }

    public static void main(String[] args) {
        Patient p = new Patient("Test", 20, "Flu", 5000);
        Doctor d = new Doctor("Doc", 40, "Therapist", 100);
        check("Unique IDs", "patient, doctor", true, p.getId() != d.getId());
        Doctor bad = new Doctor(" ", 150, "", -1);
        check("Invalid constructor input", "' ', 150, '', -1", "Unknown,0,Not assigned,0.0",
                bad.getName() + "," + bad.getAge() + "," + bad.getSpecialization() + "," + bad.getSalary());
        d.setName(null);
        d.setAge(-5);
        d.setSalary(Double.NaN);
        check("Invalid setters", "null, -5, NaN", "Doc,40,100.0",
                d.getName() + "," + d.getAge() + "," + d.getSalary());
        p.addCharge(2000);
        check("Charge", "2000 to 5000", 7000.0, p.getOutstandingBalance());
        p.payBill(3000);
        check("Payment", "3000 from 7000", 4000.0, p.getOutstandingBalance());
        check("Overpayment", "5000 from 4000", false, p.payBill(5000));
        check("Balance unchanged", "-", 4000.0, p.getOutstandingBalance());
        double[] amounts = {0, -1, Double.NaN, Double.POSITIVE_INFINITY};
        for (double a : amounts) {
            check("Bad amount", "" + a, "false,false,4000.0",
                    p.addCharge(a) + "," + p.payBill(a) + "," + p.getOutstandingBalance());
        }
    }
}
