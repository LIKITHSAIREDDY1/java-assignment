package assignment.access;

public class Base {
    private int secret = 1;
    int packageValue = 2;
    protected int protectedValue = 3;
    public int publicValue = 4;
    private void privateMethod() { System.out.println("private " + secret); }
    void packageMethod() { System.out.println("package " + packageValue); }
    protected void protectedMethod() { System.out.println("protected " + protectedValue); }
    public void publicMethod() { System.out.println("public " + publicValue); }
    public static void runInside() {
        Base b = new Base(); System.out.println(b.secret); b.privateMethod();
    }
}
