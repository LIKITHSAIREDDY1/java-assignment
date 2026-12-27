package assignment;

public class ArrayExercises {
    static long sum(int[] a) {
        long total = 0;
        for (int n : a) total += n;
        return total;
    }
    static double average(int[] a) {
        if (a.length == 0) throw new IllegalArgumentException("Empty array");
        return (double) sum(a) / a.length;
    }
    static int indexOf(int[] a, int value) {
        for (int i = 0; i < a.length; i++) if (a[i] == value) return i;
        return -1;
    }
    static boolean contains(int[] a, int value) { return indexOf(a,value) >= 0; }
    static int[] copy(int[] a) {
        int[] result = new int[a.length];
        for (int i = 0; i < a.length; i++) result[i] = a[i];
        return result;
    }
    static int[] remove(int[] a, int value) {
        int pos = indexOf(a,value);
        if (pos < 0) return copy(a);
        int[] result = new int[a.length - 1];
        for (int i = 0, j = 0; i < a.length; i++) if (i != pos) result[j++] = a[i];
        return result;
    }
    static int[] insert(int[] a, int position, int value) {
        if (position < 0 || position > a.length) throw new IndexOutOfBoundsException();
        int[] result = new int[a.length + 1];
        for (int i = 0; i < position; i++) result[i] = a[i];
        result[position] = value;
        for (int i = position; i < a.length; i++) result[i + 1] = a[i];
        return result;
    }
    static int min(int[] a) {
        if (a.length == 0) throw new IllegalArgumentException("Empty array");
        int min = a[0];
        for (int n : a) if (n < min) min = n;
        return min;
    }
    static int max(int[] a) {
        if (a.length == 0) throw new IllegalArgumentException("Empty array");
        int max = a[0];
        for (int n : a) if (n > max) max = n;
        return max;
    }
    static int[] reverse(int[] a) {
        int[] result = new int[a.length];
        for (int i = 0; i < a.length; i++) result[a.length-1-i] = a[i];
        return result;
    }
    static int occurrences(int[] a, int value) {
        int count = 0;
        for (int n : a) if (n == value) count++;
        return count;
    }
    static boolean seenBefore(int[] a, int index) {
        for (int i = 0; i < index; i++) if (a[i] == a[index]) return true;
        return false;
    }
    static int[] duplicates(int[] a) {
        int[] temp = new int[a.length];
        int count = 0;
        for (int i = 0; i < a.length; i++)
            if (!seenBefore(a,i) && occurrences(a,a[i]) > 1) temp[count++] = a[i];
        return prefix(temp,count);
    }
    static int[] prefix(int[] a, int size) {
        int[] result = new int[size];
        for (int i = 0; i < size; i++) result[i] = a[i];
        return result;
    }
    static int[] unique(int[] a) {
        int[] temp = new int[a.length];
        int count = 0;
        for (int i = 0; i < a.length; i++) if (!seenBefore(a,i)) temp[count++] = a[i];
        return prefix(temp,count);
    }
    static int[] common(int[] a, int[] b) {
        int[] temp = new int[a.length];
        int count = 0;
        for (int i = 0; i < a.length; i++)
            if (!seenBefore(a,i) && contains(b,a[i])) temp[count++] = a[i];
        return prefix(temp,count);
    }
    static int secondLargest(int[] a) {
        int largest = max(a);
        boolean found = false;
        int second = 0;
        for (int n : a) if (n < largest && (!found || n > second)) { second = n; found = true; }
        if (!found) throw new IllegalArgumentException("Two distinct values required");
        return second;
    }
    static int[] parityCounts(int[] a) {
        int even = 0, odd = 0;
        for (int n : a) if (n % 2 == 0) even++; else odd++;
        return new int[] {even,odd};
    }
    static long range(int[] a) { return (long) max(a) - min(a); }
    static boolean containsBoth(int[] a, int x, int y) { return contains(a,x) && contains(a,y); }
    // Contract: sorted distinct values from 1..100 with exactly one missing.
    static int missingOneToHundred(int[] a) {
        if (a.length != 99) throw new IllegalArgumentException("Expected 99 values");
        int expected = 1, missing = 0;
        for (int n : a) {
            if (n == expected) expected++;
            else if (missing == 0 && n == expected + 1) { missing = expected; expected += 2; }
            else throw new IllegalArgumentException("Invalid sorted sequence");
        }
        if (missing == 0) missing = expected;
        if (expected > 101 || missing > 100) throw new IllegalArgumentException("Out of range");
        return missing;
    }
    static void print(int[] a) {
        System.out.print("[");
        for (int i = 0; i < a.length; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(a[i]);
        }
        System.out.println("]");
    }
    public static void run() {
        int[] a = {12,23,5,23,12,8};
        System.out.println("Sum " + sum(a) + ", average " + average(a));
        System.out.println("Index " + indexOf(a,23) + ", contains " + contains(a,5));
        print(remove(a,23)); print(copy(a)); print(insert(a,2,99));
        System.out.println("Min " + min(a) + ", max " + max(a));
        print(reverse(a)); print(duplicates(a)); print(common(a,new int[]{5,12,90}));
        print(unique(a)); System.out.println("Second distinct " + secondLargest(a));
        print(parityCounts(a)); System.out.println("Range " + range(a));
        System.out.println(containsBoth(a,12,23));
        int[] sequence = new int[99];
        for (int i = 0; i < 99; i++) sequence[i] = i < 41 ? i+1 : i+2;
        System.out.println("Missing " + missingOneToHundred(sequence));
    }
    public static void main(String[] args) { run(); }
}
