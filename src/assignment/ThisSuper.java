package assignment;

public class ThisSuper {
    static class Parent {
        String name;
        Parent() { this.name = "Parent"; }
        Parent(String name) { this.name = name; }
        void printName() { System.out.println(name); }
    }
    static class Child extends Parent {
        String name;
        Child() { this("Child"); }
        Child(String name) { super("Parent"); this.name = name; }
        void show() {
            System.out.println(this.name + " " + super.name);
            super.printName();
        }
    }
    public static void run() { new Child().show(); new Child("Named child").show(); }
    public static void main(String[] args) { run(); }
}
