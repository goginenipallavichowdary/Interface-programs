// Question 6: Write a Java program to create an interface Drawable with a method draw() that
// takes no arguments and returns void. Create three classes Circle, Rectangle, and Triangle that
// implement the Drawable interface and override the draw() method to draw their respective
// shapes.

public class Question6DrawShapes {
    interface Drawable {
        void draw();
    }

    static class Circle implements Drawable {
        @Override
        public void draw() {
            System.out.println("Circle");
            System.out.println("  ***");
            System.out.println(" *   *");
            System.out.println("*     *");
            System.out.println(" *   *");
            System.out.println("  ***");
        }
    }

    static class Rectangle implements Drawable {
        @Override
        public void draw() {
            System.out.println("Rectangle");
            System.out.println("*******");
            System.out.println("*     *");
            System.out.println("*******");
        }
    }

    static class Triangle implements Drawable {
        @Override
        public void draw() {
            System.out.println("Triangle");
            System.out.println("   *");
            System.out.println("  * *");
            System.out.println(" *   *");
            System.out.println("*******");
        }
    }

    public static void main(String[] args) {
        Drawable[] shapes = {new Circle(), new Rectangle(), new Triangle()};
        for (Drawable shape : shapes) {
            shape.draw(); // Each draw method prints a different pattern of stars.
            System.out.println();
        }
    }
}
