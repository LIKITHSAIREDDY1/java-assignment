# Exercise guide

Numbers below match the questions in each supplied worksheet. Run a topic with `./run.ps1 -Topic N`. The source file names identify the relevant demonstrations.

## 1. Java Basics — Basics

1. A class defines a type. `new Basics()` creates an object. `printName()` is an instance method. Its signature consists of the name and parameter types.
2. `printName` prints the instance name. Replace the sample name with your own if desired.
3. The source contains single-line, block and documentation comments.
4. `run` declares and prints an int, boolean, char, float and double.
5. The local `name` shadows the instance field. The method reads the field belonging to its object.
6. `run` calls `printName` through the created object. A static method cannot directly access an instance field.

## 2. Operators — Operators

1. `arithmetic` selects addition, subtraction, multiplication or division with a switch. Division by zero is rejected explicitly.
2. `increment` and `decrement` use prefix operators on a local copy of the argument.
3–4. `equal`, `different` and the direct comparison demonstrate == and != for primitive values.
5. The booleans demonstrate &&, || and !. The first two short-circuit.
6. The relational examples use <, <=, > and >=. The worksheet spellings <== and >== are invalid.
7. `smaller` and `larger` select a value with a comparison.

## 3. Loops — Loops

1. A for loop prints the requested phrase ten times.
2. A while loop prints 1 through 20.
3. Equality and inequality are printed directly.
4. Remainder modulo two determines parity.
5. `largest` compares three values using if and else if.
6. A while loop advances by two from 10 through 100.
7. A do-while loop prints 1 through 10.
8. `isArmstrong` counts digits, raises each digit to that count by repeated multiplication, then compares the sum with the input. Zero qualifies and negative inputs do not.
9. `isPrime` tests divisors up to the square root using division in the loop bound to avoid multiplication overflow.
10. `palindrome` compares characters from opposite ends. Comparison is case-sensitive.
11. `paritySwitch` switches on the remainder. Negative odd numbers also go to the odd branch.
12. `genderSwitch` maps the worksheet's M/F input codes to labels and rejects other codes.
13. `largest(10,20,30)` demonstrates the multiple-branch comparison.

## 4. Arrays — ArrayExercises

1. `sum` accumulates into a long.
2. `average` divides the sum by the length using floating-point division and rejects an empty array.
3. `indexOf` returns the first matching index, or -1.
4. `contains` checks whether the index is nonnegative.
5. `remove` copies every element except the first match. A missing value produces a copy.
6. `copy` copies each element into a new array.
7. `insert` creates a larger array and copies values around the requested position.
8. `min` and `max` scan a nonempty array.
9. `reverse` writes each value to the opposite index in a new array.
10. `duplicates` reports each repeated value once, in first-seen order.
11. `common` returns distinct values present in both arrays.
12. `unique` retains the first occurrence of each value.
13–14. Both questions ask for the second largest value. `secondLargest` uses the second distinct value and rejects arrays with fewer than two distinct values.
15. `parityCounts` returns even and odd counts in that order.
16. `range` subtracts the minimum from the maximum using long arithmetic.
17. `containsBoth` checks both specified values, demonstrated with 12 and 23.
18. `unique` returns the deduplicated array without modifying the input.
19. `missingOneToHundred` scans a sorted sequence of 99 distinct integers from 1 through 100 and validates the sequence.

## 5. Static — StaticDemo

1. Two static fields belong to the class and two instance fields belong to each object. The class also has two static and two instance methods.
2. A static method accesses instance fields through an explicit object parameter.
3. An instance method can read static fields directly.
4. A static method calls an instance method through its parameter.
5. An instance method calls `printShared`.
6. `run` prints both kinds of fields.
7. `run` calls static and instance methods.

## 6. Strings — StringExercises

1. The example creates a literal and a new String object.
2. The + operator concatenates strings.
3. `length` demonstrates counting with indexed access. The named `length()` API supplies the bounds.
4. `slice` copies a half-open range. The worksheet's `substring` call is also shown.
5. `find` compares possible starting positions. The named `indexOf` API is shown.
6. `digitsOnly` checks a simple numeric pattern. `matches` demonstrates a regular expression.
7. The example uses `equals` for content equality.
8. The example demonstrates `equalsIgnoreCase`, `startsWith`, `endsWith` and `compareTo`. A comparison returns a negative, zero or positive result.
9. `trimSpaces` removes leading and trailing characters at or below ASCII space. `trim` is also shown.
10. `replaceChar` scans and replaces characters. The named `replace` API is shown.
11. `splitChar` separates at a character and preserves empty parts. Java's `split` uses a regular expression and normally discards trailing empty parts.
12. `String.valueOf` converts a number to text. `decimal` shows repeated division for an integer.
13. The boxed integer's `toString` is demonstrated.
14. `changeCase` handles ASCII letters manually. The standard upper and lower case methods are also shown and support broader character handling.

## 7. Inheritance — InheritanceDemo

The worksheet has no numbered list. A, B and C form a chain. Each defines two specific methods and overrides `speak`. The demo calls available methods on each object, then calls `speak` through A references to B and C. Instance methods dispatch to the runtime class. Fields are hidden, and field selection follows the declared reference type. The A references therefore read A's label even when the objects are B and C.

## 8. Access Modifiers — access/Base, access/SamePackage, other/OtherPackage

1. `Base.runInside` accesses the private field and method. A separate subclass cannot access them directly.
2. `AccessPeer` demonstrates package-private access from an unrelated class in the same package.
3. Protected members are available within the package and to subclasses in other packages under Java's protected-access rules. An unrelated class in another package cannot access them. A cross-package subclass cannot use an arbitrary Base reference to access a protected instance member.
4. Public members are available from both packages.

## 9. Abstract Class — AbstractDemo

1. `AbstractDemo` declares abstract `area` and concrete `describe`.
2. `Rectangle` implements the abstract method. A base reference calls the inherited concrete method.
3. The rectangle instance calls `area`.
4. The same instance calls `describe`. An abstract class cannot be instantiated directly.

## 10. Interfaces — InterfaceDemo

1. `One` has one method implemented by `Impl`.
2. `Partial` implements one of two methods and remains abstract. A concrete class must implement both, as `Complete` does.
3. Interface references call the implementations.
4. `Impl` implements several interfaces.
5. `Left` and `Right` declare the same signature. One public implementation satisfies both.
6. `WithDefault` supplies `greet`, inherited without an override.
7. `ChildContract` extends `PublicContract`.
8. `PublicContract` has a constant and a method.
9. Private and protected **nested** interfaces are shown inside the enclosing class. Top-level interfaces cannot be private or protected.
10. Interface fields are implicitly public static final. Private or protected interface fields are illegal.
11. `VALUE` and `CONSTANT` are implicitly public static final. Explicit modifiers are optional.

## 11. This and Super — ThisSuper

1. `show` reads the current object's field with `this`.
2. `super.name` selects the parent's hidden field.
3. The no-argument child constructor delegates with `this("Child")`.
4. The argument constructor receives that value.
5. The argument constructor calls the parent constructor with `super("Parent")`.
6. Constructor invocations `this(...)` and `super(...)` cannot be used in ordinary methods. Methods can use `this.field`, `super.field` and `super.method()` where accessible.

## 12. Constructors — ConstructorDemo

1. `Item` has zero-, one- and two-argument constructors. A no-argument constructor written explicitly is distinct from the compiler-provided default constructor.
2. The child constructors call both forms of the parent constructor.
3. `Item` demonstrates public, protected, package-private and private constructors. Private constructors are called inside the class.
4. Constructors have no return type. Adding int or String declares a method if a return type is supplied, not a constructor.
5. A constructor runs during object creation. It cannot be called again on an existing object. Use a normal method to reset state when needed.

## 13. Method Overloading — Overloading

1. The two int `add` methods have different parameter counts.
2. The `describe` overloads vary parameter counts and types.
3. Identical names and identical parameter types in the same order cannot be declared twice. Different parameter names do not distinguish signatures.
4. The int and double `add` overloads have different parameter types.
5. Return type alone cannot distinguish overloads. The invalid examples in `tests/negative` are checked by the test script.

## 14. Exceptions — ExceptionDemo

1. Run `java -cp build/classes assignment.ExceptionDemo uncaught` for the deliberately unhandled arithmetic exception.
2. `run` catches division by zero.
3. `divide` throws an unchecked exception without declaring it. The main method's uncaught branch calls it without a try block.
4. `handle` has separate catch blocks for different exception types. Specific subclasses precede their parents.
5. `validateAge` throws a checked exception with a message.
6. `InvalidAgeException` is a custom exception.
7. The finally block runs after normal completion or an exception in these examples.
8–18. `fail` cases 1–11 generate ArithmeticException, ArrayIndexOutOfBoundsException, ClassNotFoundException, FileNotFoundException, IOException, NoSuchFieldException, NoSuchMethodException, NullPointerException, NumberFormatException, StringIndexOutOfBoundsException and SQLException respectively. The file, I/O and SQL examples explicitly throw representative checked exceptions without requiring a missing file or database.

## 15. Java I/O — IoDemo and Xlsx

1–2. `readBytes` and `writeBytes` use file input and output streams with UTF-8.
3–4. The buffered flag wraps those streams with buffered streams.
5–6. `readChars` and `writeChars` use FileReader and FileWriter.
7–8. The buffered flag wraps readers and writers with BufferedReader and BufferedWriter.
9. `Properties.load` reads the sample properties file.
10–11. `Xlsx.read` reads the first worksheet's stored values and `Xlsx.write` creates a minimal workbook. The demo writes and reads `build/demo-data/students.xlsx`. This example does not calculate formulas or preserve formatting.

## 16. Collections — CollectionsDemo

1. The ArrayList starts with ten strings. The example adds an item, iterates with an Iterator, inserts at an index, removes by value and index, updates with set, checks an index with get, checks size and membership, then clears the list. An index must be in range before calling get.
2. The HashMap starts with ten student ID and name pairs. It demonstrates put, get, copying, containsKey, containsValue, isEmpty, size, key and value iteration, conditional removal and putAll. HashMap iteration order is unspecified.
3. The HashSet starts with ten strings and demonstrates add, duplicate rejection, contains, iteration, union, intersection, difference, remove, size, isEmpty and clear. HashSet has no guaranteed iteration order.
