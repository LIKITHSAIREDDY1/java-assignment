package assignment;

public class Main {
    public static void main(String[] args) throws Exception {
        int topic = 0;
        if (args.length > 0) {
            for (int i = 0; i < args[0].length(); i++) {
                char c = args[0].charAt(i);
                if (c < '0' || c > '9' || topic > 16) throw new IllegalArgumentException("Use topic 1..16 or 0");
                topic = topic * 10 + c - '0';
            }
        }
        if (topic < 0 || topic > 16) throw new IllegalArgumentException("Use topic 1..16 or 0");
        for (int n = 1; n <= 16; n++) {
            if (topic != 0 && topic != n) continue;
            System.out.println("\n--- Topic " + n + " ---");
            switch (n) {
                case 1: Basics.run(); break;
                case 2: Operators.run(); break;
                case 3: Loops.run(); break;
                case 4: ArrayExercises.run(); break;
                case 5: StaticDemo.run(); break;
                case 6: StringExercises.run(); break;
                case 7: InheritanceDemo.run(); break;
                case 8: assignment.other.OtherPackage.run(); break;
                case 9: AbstractDemo.run(); break;
                case 10: InterfaceDemo.run(); break;
                case 11: ThisSuper.run(); break;
                case 12: ConstructorDemo.run(); break;
                case 13: Overloading.run(); break;
                case 14: ExceptionDemo.run(); break;
                case 15: IoDemo.run(); break;
                case 16: CollectionsDemo.run(); break;
            }
        }
    }
}
