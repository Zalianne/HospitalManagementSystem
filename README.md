# Hospital Management System

Java console application demonstrating encapsulation, inheritance, overriding, an interface (Billable),
aggregation (Department - Doctor), association (Appointment - Patient, Doctor)
and composition (Appointment - AppointmentDetails).

Person is the direct superclass of Patient and Doctor; Object is their indirect superclass.

## How to run
IntelliJ IDEA: open the project, mark `src` as Sources Root, run `Main`.

Terminal:

    javac -d out src/*.java
    java -cp out Main

Unit checks:

    javac -d out src/*.java test/Tests.java
    java -cp out Tests

IDs at startup: patients 1-3, doctors 4-6.

## Test evidence
- Class checks: docs/test-results.txt
- Menu run (update specialization, unknown ID, invalid input, exit): docs/menu-run.txt
- UML: docs/uml.png
