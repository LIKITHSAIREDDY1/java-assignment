package assignment;

public class Checks {
    static int count;
    static void check(boolean condition, String name) {
        count++;
        if (!condition) throw new AssertionError(name);
    }
    static void same(int[] a, int[] b) {
        check(a.length == b.length,"array length");
        for (int i = 0; i < a.length; i++) check(a[i] == b[i],"array element " + i);
    }
    public static void main(String[] args) {
        check(Loops.isPrime(2) && Loops.isPrime(17) && !Loops.isPrime(1) && !Loops.isPrime(49),"prime");
        check(Loops.isArmstrong(0) && Loops.isArmstrong(153) && !Loops.isArmstrong(154)
                && !Loops.isArmstrong(-153),"Armstrong");
        check(Loops.palindrome("") && Loops.palindrome("abba") && !Loops.palindrome("Abba"),"palindrome");
        check(Loops.largest(-2,-5,-3) == -2,"largest");
        check(Loops.paritySwitch(-3).equals("ODD"),"negative parity");
        int[] a = {3,1,3,2,1};
        check(ArrayExercises.sum(a) == 10 && ArrayExercises.average(a) == 2,"sum and average");
        check(ArrayExercises.indexOf(a,9) == -1 && ArrayExercises.containsBoth(a,1,3),"search");
        same(ArrayExercises.remove(a,3),new int[]{1,3,2,1});
        same(ArrayExercises.insert(a,0,9),new int[]{9,3,1,3,2,1});
        same(ArrayExercises.insert(a,5,9),new int[]{3,1,3,2,1,9});
        same(ArrayExercises.reverse(a),new int[]{1,2,3,1,3});
        same(ArrayExercises.duplicates(a),new int[]{3,1});
        same(ArrayExercises.unique(a),new int[]{3,1,2});
        same(ArrayExercises.common(a,new int[]{1,5,3}),new int[]{3,1});
        check(ArrayExercises.secondLargest(new int[]{-5,-2,-2,-9}) == -5,"second distinct");
        boolean rejected = false;
        try { ArrayExercises.secondLargest(new int[]{4,4}); } catch (IllegalArgumentException e) { rejected = true; }
        check(rejected,"reject duplicate-only");
        int[] sequence = new int[99];
        for (int i = 0; i < 99; i++) sequence[i] = i+2;
        check(ArrayExercises.missingOneToHundred(sequence) == 1,"missing first");
        for (int i = 0; i < 99; i++) sequence[i] = i+1;
        check(ArrayExercises.missingOneToHundred(sequence) == 100,"missing last");
        check(StringExercises.find("ababa","aba") == 0 && StringExercises.find("abc","x") == -1,"find");
        check(StringExercises.slice("abc",1,3).equals("bc"),"slice");
        check(StringExercises.decimal(Integer.MIN_VALUE).equals("-2147483648"),"decimal minimum");
        check(StringExercises.trimSpaces("  a  ").equals("a"),"trim");
        check(StringExercises.changeCase("JaVa",true).equals("JAVA"),"case");
        System.out.println("Passed " + count + " checks.");
    }
}
