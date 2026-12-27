package assignment;

public class ConstructorDemo {
    static class Parent {
        String name;
        Parent() { this("Default"); }
        Parent(String name) { this.name = name; }
    }
    static class Child extends Parent {
        Child() { super(); }
        Child(String name) { super(name); }
    }
    static class Item {
        int id; String name;
        public Item() { this(0,"Unnamed"); }
        protected Item(int id) { this(id,"Unnamed"); }
        Item(int id, String name) { this.id = id; this.name = name; }
        private Item(String name) { this(0,name); }
        static void demonstratePrivate() { System.out.println(new Item("Private").name); }
        void show() { System.out.println(id + " " + name); }
    }
    public static void run() {
        new Item().show(); new Item(1).show(); new Item(2,"Two").show();
        Item.demonstratePrivate();
        System.out.println(new Child().name + " " + new Child("Named").name);
    }
    public static void main(String[] args) { run(); }
}
