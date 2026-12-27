package assignment.access;

public class SamePackage extends Base {
    public void demonstrate() {
        System.out.println(packageValue + " " + protectedValue + " " + publicValue);
        packageMethod(); protectedMethod(); publicMethod();
        // secret and privateMethod are inaccessible here.
    }
}
