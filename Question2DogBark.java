// Question 2: Write a Java program to create a Animal interface with a method called bark() that
// takes no arguments and returns void. Create a Dog class that implements Animal and overrides
// speak() to print "Dog is barking".

public class Question2DogBark {
    interface Animal {
        void bark();
        void speak(); // The worksheet asks Dog to override this method too.
    }

    static class Dog implements Animal {
        @Override
        public void bark() {
            System.out.println("Dog is barking");
        }

        @Override
        public void speak() {
            bark(); // Reuse the dog's bark when it speaks.
        }
    }

    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.speak();
    }
}
