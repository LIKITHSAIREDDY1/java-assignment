package assignment.access;

/** An unrelated class in the same package can access package and protected members. */
public class AccessPeer {
    public static void demonstrate() {
        Base base = new Base();
        System.out.println(base.packageValue + " " + base.protectedValue);
        base.packageMethod();
        base.protectedMethod();
    }
}
