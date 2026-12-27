package assignment;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

public class ExceptionDemo {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) { super(message); }
    }
    static int divide(int a, int b) { return a / b; }
    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Age must be at least 18");
    }
    static void fail(int test) throws Exception {
        switch (test) {
            case 1: divide(1,0); break;
            case 2: int[] a = {1}; System.out.println(a[2]); break;
            case 3: Class.forName("assignment.NoSuchClass"); break;
            case 4: throw new FileNotFoundException("Example missing file");
            case 5: throw new IOException("Example I/O failure");
            case 6: ExceptionDemo.class.getDeclaredField("missing"); break;
            case 7: ExceptionDemo.class.getDeclaredMethod("missing"); break;
            case 8: String s = null; System.out.println(s.length()); break;
            case 9: Integer.parseInt("not a number"); break;
            case 10: "abc".charAt(9); break;
            case 11: throw new SQLException("Example database error");
            default: throw new IllegalArgumentException("Unknown test");
        }
    }
    static void handle(int test) {
        try { fail(test); }
        catch (ArithmeticException e) { System.out.println("ArithmeticException"); }
        catch (IndexOutOfBoundsException e) { System.out.println("Index error: " + e.getClass().getName()); }
        catch (FileNotFoundException e) { System.out.println("FileNotFoundException"); }
        catch (IOException e) { System.out.println("IOException"); }
        catch (ClassNotFoundException e) { System.out.println("ClassNotFoundException"); }
        catch (NoSuchFieldException e) { System.out.println("NoSuchFieldException"); }
        catch (NoSuchMethodException e) { System.out.println("NoSuchMethodException"); }
        catch (NullPointerException e) { System.out.println("NullPointerException"); }
        catch (NumberFormatException e) { System.out.println("NumberFormatException"); }
        catch (SQLException e) { System.out.println("SQLException"); }
        catch (Exception e) { System.out.println("Other exception: " + e.getClass().getName()); }
        finally { System.out.println("finally executed"); }
    }
    public static void run() {
        try { System.out.println(divide(10,0)); }
        catch (ArithmeticException e) { System.out.println("Division by zero handled"); }
        try { validateAge(16); }
        catch (InvalidAgeException e) { System.out.println(e.getMessage()); }
        for (int i = 1; i <= 11; i++) handle(i);
    }
    public static void main(String[] args) {
        if (args.length > 0) divide(1,0); // Deliberately uncaught example.
        else run();
    }
}
