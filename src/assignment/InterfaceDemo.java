package assignment;

public class InterfaceDemo {
    interface One { void act(); }
    interface Two { void first(); void second(); }
    abstract static class Partial implements Two {
        public void first() { System.out.println("first"); }
        // An abstract class may leave second unimplemented.
    }
    static class Complete extends Partial {
        public void second() { System.out.println("second"); }
    }
    interface Left { void shared(); }
    interface Right { void shared(); }
    interface Extra { void extra(); }
    interface WithDefault {
        int VALUE = 10;
        default void greet() { System.out.println("default greeting"); }
    }
    public interface PublicContract {
        int CONSTANT = 42;
        void show();
    }
    private interface PrivateContract { int VALUE = 7; }
    protected interface ProtectedContract { int VALUE = 8; }
    interface ChildContract extends PublicContract { void more(); }
    static class Impl implements One, Left, Right, Extra, WithDefault, ChildContract,
            PrivateContract, ProtectedContract {
        public void act() { System.out.println("act"); }
        public void shared() { System.out.println("one implementation for both"); }
        public void extra() { System.out.println("extra"); }
        public void show() { System.out.println(PublicContract.CONSTANT); }
        public void more() { System.out.println(PrivateContract.VALUE + " " + ProtectedContract.VALUE); }
    }
    public static void run() {
        Impl impl = new Impl();
        One one = impl; one.act();
        Two two = new Complete(); two.first(); two.second();
        Left left = impl; Right right = impl; left.shared(); right.shared();
        Extra extra = impl; extra.extra();
        WithDefault defaults = impl; defaults.greet(); System.out.println(WithDefault.VALUE);
        ChildContract child = impl; child.show(); child.more();
    }
    public static void main(String[] args) { run(); }
}
