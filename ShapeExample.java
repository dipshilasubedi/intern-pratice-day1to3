        abstract class Shape {
        abstract void area();
    }

class Circle extends Shape {
    void area() {
        System.out.println("This is circle");
    }
}
    class Rectangle  extends Shape {
        void area() {
            System.out.println("This is rectangle");
        }
    }
    public class ShapeExample {
        public static void main(String[] args) {
            Shape s1 = new Circle();
            Shape s2 = new Rectangle();
            s1.area();
            s2.area();
        }
    }

