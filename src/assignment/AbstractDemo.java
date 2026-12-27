package assignment;

public abstract class AbstractDemo {
    abstract double area();
    void describe() { System.out.println("Area: " + area()); }
    static class Rectangle extends AbstractDemo {
        private final double width, height;
        Rectangle(double width, double height) { this.width = width; this.height = height; }
        @Override double area() { return width * height; }
    }
    public static void run() {
        Rectangle rectangle = new Rectangle(4,5);
        AbstractDemo shape = rectangle;
        shape.describe(); System.out.println(rectangle.area()); rectangle.describe();
    }
    public static void main(String[] args) { run(); }
}
