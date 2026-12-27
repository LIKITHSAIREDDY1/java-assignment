package assignment;

public class InheritanceDemo {
    static class A {
        String label = "A";
        void a1() { System.out.println("A1"); }
        void a2() { System.out.println("A2"); }
        void speak() { System.out.println("A speaks"); }
    }
    static class B extends A {
        String label = "B";
        void b1() { System.out.println("B1"); }
        void b2() { System.out.println("B2"); }
        @Override void speak() { System.out.println("B speaks"); }
    }
    static class C extends B {
        String label = "C";
        void c1() { System.out.println("C1"); }
        void c2() { System.out.println("C2"); }
        @Override void speak() { System.out.println("C speaks"); }
    }
    public static void run() {
        A a = new A(); B b = new B(); C c = new C();
        a.a1(); a.a2(); a.speak();
        b.a1(); b.a2(); b.b1(); b.b2(); b.speak();
        c.a1(); c.a2(); c.b1(); c.b2(); c.c1(); c.c2(); c.speak();
        A parentB = b, parentC = c;
        parentB.speak(); parentC.speak();
        System.out.println(a.label + " " + b.label + " " + c.label);
        System.out.println("A-typed fields: " + parentB.label + " " + parentC.label);
        System.out.println("B-typed field on C: " + ((B)c).label);
    }
    public static void main(String[] args) { run(); }
}
