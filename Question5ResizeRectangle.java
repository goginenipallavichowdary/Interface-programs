// Question 5: Write a Java program to create an interface Resizable with methods resizeWidth(int
// width) and resizeHeight(int height) that allow an object to be resized. Create a class
// Rectangle that implements the Resizable interface and implements the resize methods.

public class Question5ResizeRectangle {
    interface Resizable {
        void resizeWidth(int width);
        void resizeHeight(int height);
    }

    static class Rectangle implements Resizable {
        private int width;
        private int height;

        Rectangle(int width, int height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public void resizeWidth(int width) {
            this.width = width; // Change only the stored width.
        }

        @Override
        public void resizeHeight(int height) {
            this.height = height;
        }

        void printSize() {
            System.out.println(width + " x " + height);
        }
    }

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(4, 3);
        System.out.print("Before resizing: ");
        rectangle.printSize();
        rectangle.resizeWidth(8);
        rectangle.resizeHeight(5);
        System.out.print("After resizing: ");
        rectangle.printSize();
    }
}
