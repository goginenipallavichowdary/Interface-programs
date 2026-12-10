// Question 8: Write a Java program to create an interface Playable with a method play() that
// takes no arguments and returns void. Create three classes Football, Volleyball, and Basketball
// that implement the Playable interface and override the play() method to play the respective
// sports.

public class Question8PlaySports {
    interface Playable {
        void play();
    }

    static class Football implements Playable {
        @Override
        public void play() {
            System.out.println("Football: pass the ball to a teammate.");
        }
    }

    static class Volleyball implements Playable {
        @Override
        public void play() {
            System.out.println("Volleyball: serve the ball over the net.");
        }
    }

    static class Basketball implements Playable {
        @Override
        public void play() {
            System.out.println("Basketball: shoot the ball into the hoop.");
        }
    }

    public static void main(String[] args) {
        Playable[] sports = {new Football(), new Volleyball(), new Basketball()};
        for (Playable sport : sports) {
            sport.play(); // Call the play method for this sport.
        }
    }
}
