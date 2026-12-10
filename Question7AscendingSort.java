// Question 7: Write a Java program to create an interface Sortable with a method sort() that
// sorts an array of integers in ascending order. Create two classes BubbleSort and SelectionSort
// that implement the Sortable interface and provide their own implementations of the sort()
// method.

import java.util.Arrays;

public class Question7AscendingSort {
    interface Sortable {
        void sort();
    }

    static void swap(int[] numbers, int first, int second) {
        int saved = numbers[first];
        numbers[first] = numbers[second];
        numbers[second] = saved;
    }

    static class BubbleSort implements Sortable {
        private final int[] numbers;

        BubbleSort(int[] numbers) {
            this.numbers = numbers;
        }

        @Override
        public void sort() {
            // Each pass moves the largest remaining number to the right.
            for (int end = numbers.length - 1; end > 0; end--) {
                for (int i = 0; i < end; i++) {
                    if (numbers[i] > numbers[i + 1]) {
                        swap(numbers, i, i + 1);
                    }
                }
            }
        }
    }

    static class SelectionSort implements Sortable {
        private final int[] numbers;

        SelectionSort(int[] numbers) {
            this.numbers = numbers;
        }

        @Override
        public void sort() {
            for (int start = 0; start < numbers.length - 1; start++) {
                int smallest = start;
                // Find the smallest remaining number and move it to the front.
                for (int i = start + 1; i < numbers.length; i++) {
                    if (numbers[i] < numbers[smallest]) {
                        smallest = i;
                    }
                }
                swap(numbers, start, smallest);
            }
        }
    }

    public static void main(String[] args) {
        int[] first = {4, 2, 5, 2, 1};
        int[] second = first.clone(); // Let each sorter start with the same values.
        Sortable bubble = new BubbleSort(first);
        Sortable selection = new SelectionSort(second);
        bubble.sort();
        selection.sort();
        System.out.println("Bubble sort: " + Arrays.toString(first));
        System.out.println("Selection sort: " + Arrays.toString(second));
    }
}
