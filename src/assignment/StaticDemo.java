package assignment;

public class StaticDemo {
    static int count = 0;
    static String academy = "JALA";
    int id;
    String name;
    StaticDemo(int id, String name) { this.id = id; this.name = name; count++; }
    static void printShared() { System.out.println(academy + " " + count); }
    static void printStudent(StaticDemo student) { student.printDetails(); }
    void printDetails() { System.out.println(id + " " + name + " " + academy); }
    void printAll() { printShared(); printDetails(); }
    public static void run() {
        StaticDemo student = new StaticDemo(1,"Alex");
        System.out.println(count + " " + academy + " " + student.id + " " + student.name);
        printShared(); printStudent(student); student.printAll();
    }
    public static void main(String[] args) { run(); }
}
