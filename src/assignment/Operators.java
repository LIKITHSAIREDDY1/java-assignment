package assignment;

public class Operators {
    static double arithmetic(double a, double b, char operator) {
        switch (operator) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/':
                if (b == 0) throw new ArithmeticException("Division by zero");
                return a / b;
            default: throw new IllegalArgumentException("Unknown operator");
        }
    }
    static int increment(int n) { return ++n; }
    static int decrement(int n) { return --n; }
    static boolean equal(int a, int b) { return a == b; }
    static boolean different(int a, int b) { return a != b; }
    static int smaller(int a, int b) { return a < b ? a : b; }
    static int larger(int a, int b) { return a > b ? a : b; }
    public static void run() {
        int a = 10, b = 4;
        System.out.println(arithmetic(a,b,'+') + " " + arithmetic(a,b,'-') + " "
            + arithmetic(a,b,'*') + " " + arithmetic(a,b,'/'));
        System.out.println(increment(a) + " " + decrement(a));
        System.out.println(equal(a,b) + " " + different(a,b));
        System.out.println(a == b);
        boolean p = a > 0, q = b > 0;
        System.out.println((p && q) + " " + (p || q) + " " + !p);
        System.out.println((a < b) + " " + (a <= b) + " " + (a > b) + " " + (a >= b));
        System.out.println(smaller(a,b) + " " + larger(a,b));
    }
    public static void main(String[] args) { run(); }
}
