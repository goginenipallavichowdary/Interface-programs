// Question 1: Write a Java program to create an interface Shape with the getArea() method. Create
// three classes Rectangle, Circle, and Triangle that implement the Shape interface. Implement the
// getArea() method for each of the three classes.

import java.util.Locale;

public class Question1ShapeArea {
    interface Shape {
        double getArea(); // Each shape supplies its own area formula.
    }

    static class Rectangle implements Shape {
        private final double width;
        private final double height;

        Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public double getArea() {
            return width * height;
        }
    }

    static class Circle implements Shape {
        private final double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        @Override
        public double getArea() {
            return Math.PI * radius * radius;
        }
    }

    static class Triangle implements Shape {
        private final double base;
        private final double height;

        Triangle(double base, double height) {
            this.base = base;
            this.height = height;
        }

        @Override
        public double getArea() {
            return base * height / 2.0;
        }
    }

    public static void main(String[] args) {
        Shape rectangle = new Rectangle(4, 5);
        Shape circle = new Circle(3);
        Shape triangle = new Triangle(6, 4);
        // %.2f prints the area with two decimal places.
        System.out.printf(Locale.ROOT, "Rectangle area = %.2f%n", rectangle.getArea());
        System.out.printf(Locale.ROOT, "Circle area = %.2f%n", circle.getArea());
        System.out.printf(Locale.ROOT, "Triangle area = %.2f%n", triangle.getArea());
    }
}
