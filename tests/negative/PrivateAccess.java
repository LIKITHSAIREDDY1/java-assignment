class Parent { private int secret; }
class PrivateAccess extends Parent { int read() { return secret; } }
