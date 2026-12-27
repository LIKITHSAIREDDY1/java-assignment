package assignment;

/** Class, object, method signature, primitive types and variable scope. */
public class Basics {
    private String name = "Job Seeker";

    public void printName() { System.out.println(name); }

    public static void run() {
        // A single-line comment
        /* A
           multi-line comment */
        /** Documentation comments describe declarations for Javadoc. */
        int age = 21;
        boolean ready = true;
        char grade = 'A';
        float score = 82.5f;
        double average = 85.75;
        Basics student = new Basics();
        String name = "Local name";
        System.out.println(age + " " + ready + " " + grade + " " + score + " " + average);
        System.out.println(name);
        student.printName();
    }
    public static void main(String[] args) { run(); }
}
