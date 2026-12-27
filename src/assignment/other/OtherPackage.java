package assignment.other;

import assignment.access.Base;

public class OtherPackage extends Base {
    public void demonstrate() {
        System.out.println(protectedValue + " " + publicValue);
        protectedMethod(); publicMethod();
        // Cross-package protected access is through the subclass instance.
    }
    public static void run() {
        Base.runInside();
        assignment.access.AccessPeer.demonstrate();
        new assignment.access.SamePackage().demonstrate();
        new OtherPackage().demonstrate();
        Base b = new Base(); System.out.println(b.publicValue); b.publicMethod();
    }
    public static void main(String[] args) { run(); }
}
