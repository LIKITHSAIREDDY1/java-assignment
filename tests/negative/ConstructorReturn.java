class ConstructorReturn {
    int ConstructorReturn() { return 1; }
    static void test() { new ConstructorReturn().ConstructorReturn(); }
}
class BadConstructorReturn {
    int value;
    BadConstructorReturn() { return 1; }
}
