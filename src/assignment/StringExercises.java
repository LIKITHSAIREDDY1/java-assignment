package assignment;

public class StringExercises {
    static int length(String s) {
        int n = 0;
        while (n < s.length()) n++;
        return n;
    }
    static String slice(String s, int start, int end) {
        if (start < 0 || end < start || end > s.length()) throw new IndexOutOfBoundsException();
        String result = "";
        for (int i = start; i < end; i++) result += s.charAt(i);
        return result;
    }
    static int find(String s, String needle) {
        for (int i = 0; i <= s.length() - needle.length(); i++) {
            int j = 0;
            while (j < needle.length() && s.charAt(i+j) == needle.charAt(j)) j++;
            if (j == needle.length()) return i;
        }
        return -1;
    }
    static int compare(String a, String b, boolean ignoreAsciiCase) {
        int i = 0;
        while (i < a.length() && i < b.length()) {
            char x = a.charAt(i), y = b.charAt(i);
            if (ignoreAsciiCase) { x = lower(x); y = lower(y); }
            if (x != y) return x - y;
            i++;
        }
        return a.length() - b.length();
    }
    static char lower(char c) { return c >= 'A' && c <= 'Z' ? (char)(c+32) : c; }
    static char upper(char c) { return c >= 'a' && c <= 'z' ? (char)(c-32) : c; }
    static String changeCase(String s, boolean toUpper) {
        String result = "";
        for (int i = 0; i < s.length(); i++) result += toUpper ? upper(s.charAt(i)) : lower(s.charAt(i));
        return result;
    }
    static String trimSpaces(String s) {
        int start = 0, end = s.length();
        while (start < end && s.charAt(start) <= ' ') start++;
        while (end > start && s.charAt(end-1) <= ' ') end--;
        return slice(s,start,end);
    }
    static String replaceChar(String s, char from, char to) {
        String result = "";
        for (int i = 0; i < s.length(); i++) result += s.charAt(i) == from ? to : s.charAt(i);
        return result;
    }
    static String[] splitChar(String s, char delimiter) {
        int count = 1;
        for (int i = 0; i < s.length(); i++) if (s.charAt(i) == delimiter) count++;
        String[] result = new String[count];
        int start = 0, pos = 0;
        for (int i = 0; i < s.length(); i++) if (s.charAt(i) == delimiter) {
            result[pos++] = slice(s,start,i); start = i+1;
        }
        result[pos] = slice(s,start,s.length());
        return result;
    }
    static boolean digitsOnly(String s) {
        if (s.length() == 0) return false;
        for (int i = 0; i < s.length(); i++) if (s.charAt(i) < '0' || s.charAt(i) > '9') return false;
        return true;
    }
    static String decimal(int n) {
        if (n == 0) return "0";
        long value = n;
        boolean negative = value < 0;
        if (negative) value = -value;
        String result = "";
        while (value > 0) { result = (char)('0' + value % 10) + result; value /= 10; }
        return negative ? "-" + result : result;
    }
    public static void run() {
        String literal = "Java", constructed = new String("Java");
        System.out.println(literal + " " + constructed + " " + (literal + " basics"));
        System.out.println(length(literal) + " " + slice(literal,1,3) + " " + find(literal,"va"));
        System.out.println(compare(literal,constructed,false) == 0);
        System.out.println(compare("JAVA","java",true) == 0);
        System.out.println(find(literal,"Ja") == 0);
        System.out.println(slice(literal,2,4) + " " + compare("a","b",false));
        System.out.println(trimSpaces("  Java  ") + " " + replaceChar("java",'a','o'));
        for (String part : splitChar("a,b,c",',')) System.out.println(part);
        System.out.println(decimal(123) + " " + decimal(-42));
        System.out.println(changeCase("Java",true) + " " + changeCase("Java",false));
        System.out.println(digitsOnly("123"));
        // The named library methods are required by the worksheet.
        String s = "  Java,123  ";
        System.out.println(s.length() + " " + s.substring(2,6) + " " + s.indexOf(","));
        System.out.println("123".matches("[0-9]+"));
        System.out.println("Java".equals("Java") + " " + "Java".equalsIgnoreCase("JAVA"));
        System.out.println("Java".startsWith("Ja") + " " + "Java".endsWith("va") + " " + "a".compareTo("b"));
        System.out.println(s.trim().replace(',', ':'));
        for (String part : "a,b,c".split(",")) System.out.println(part);
        Integer boxed = 42;
        System.out.println(String.valueOf(123) + " " + boxed.toString());
        System.out.println("Java".toUpperCase() + " " + "Java".toLowerCase());
    }
    public static void main(String[] args) { run(); }
}
