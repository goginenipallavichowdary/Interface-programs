// Question 3: Write a Java program to create an interface Flyable with a method called fly_obj().
// Create three classes Spacecraft, Airplane, and Helicopter that implement the Flyable interface.
// Implement the fly_obj() method for each of the three classes.

public class Question3FlyingObjects {
    interface Flyable {
        void fly_obj(); // Use the method name from the worksheet.
    }

    static class Spacecraft implements Flyable {
        @Override
        public void fly_obj() {
            System.out.println("The spacecraft travels into space.");
        }
    }

    static class Airplane implements Flyable {
        @Override
        public void fly_obj() {
            System.out.println("The airplane takes off from the runway.");
        }
    }

    static class Helicopter implements Flyable {
        @Override
        public void fly_obj() {
            System.out.println("The helicopter lifts straight up.");
        }
    }

    public static void main(String[] args) {
        Flyable[] vehicles = {new Spacecraft(), new Airplane(), new Helicopter()};
        for (Flyable vehicle : vehicles) {
            vehicle.fly_obj(); // The object's class decides which method runs.
        }
    }
}
