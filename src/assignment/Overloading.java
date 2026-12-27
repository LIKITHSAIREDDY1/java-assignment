package assignment;

public class Overloading {
    static int add(int a, int b) { return a+b; }
    static int add(int a, int b, int c) { return a+b+c; }
    static String describe(int n) { return "Number: " + n; }
    static String describe(String s) { return "Text: " + s; }
    static String describe(int n, boolean flag) { return n + " " + flag; }
    static double add(double a, double b) { return a+b; }
    public static void run() {
        System.out.println(add(1,2) + " " + add(1,2,3) + " " + add(1.5,2.5));
        System.out.println(describe(3)); System.out.println(describe("hello"));
        System.out.println(describe(3,true));
    }
    public static void main(String[] args) { run(); }
}
