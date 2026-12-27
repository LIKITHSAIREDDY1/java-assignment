package assignment;

public class Loops {
    static boolean isEven(int n) { return n % 2 == 0; }
    static int largest(int a, int b, int c) {
        if (a >= b && a >= c) return a;
        else if (b >= c) return b;
        else return c;
    }
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int d = 2; d <= n / d; d++) if (n % d == 0) return false;
        return true;
    }
    static boolean isArmstrong(int n) {
        if (n < 0) return false;
        int digits = 1, t = n;
        while (t >= 10) { digits++; t /= 10; }
        long sum = 0;
        t = n;
        do {
            int digit = t % 10;
            long power = 1;
            for (int i = 0; i < digits; i++) power *= digit;
            sum += power;
            t /= 10;
        } while (t > 0);
        return sum == n;
    }
    static boolean palindrome(String s) {
        if (s == null) return false;
        int left = 0, right = s.length() - 1;
        while (left < right) if (s.charAt(left++) != s.charAt(right--)) return false;
        return true;
    }
    static String paritySwitch(int n) {
        switch (n % 2) {
            case 0: return "EVEN";
            default: return "ODD";
        }
    }
    static String genderSwitch(char c) {
        switch (c) {
            case 'M': case 'm': return "Male";
            case 'F': case 'f': return "Female";
            default: return "Invalid input";
        }
    }
    public static void run() {
        for (int i = 0; i < 10; i++) System.out.println("Bright IT Career");
        int i = 1;
        while (i <= 20) System.out.print(i++ + " ");
        System.out.println();
        System.out.println(5 == 5); // equality and inequality
        System.out.println(5 != 6);
        System.out.println(isEven(7) ? "Even" : "Odd");
        System.out.println(largest(4, 9, 6));
        i = 10;
        while (i <= 100) { System.out.print(i + " "); i += 2; }
        System.out.println();
        i = 1;
        do { System.out.print(i++ + " "); } while (i <= 10);
        System.out.println();
        System.out.println(isArmstrong(153) + " " + isPrime(17) + " " + palindrome("madam"));
        System.out.println(paritySwitch(-3) + " " + genderSwitch('F'));
        System.out.println(largest(10,20,30));
    }
    public static void main(String[] args) { run(); }
}
