// Question 11: Write a Java program to create an interface Sortable with a method sort (int[]
// array) that sorts an array of integers in descending order. Create two classes QuickSort and
// MergeSort that implement the Sortable interface and provide their own implementations of the
// sort() method.

import java.util.Arrays;

public class Question11DescendingSort {
    interface Sortable {
        void sort(int[] array);
    }

    static class QuickSort implements Sortable {
        @Override
        public void sort(int[] array) {
            quickSort(array, 0, array.length - 1);
        }

        private void quickSort(int[] array, int left, int right) {
            if (left >= right) {
                return; // A range with at most one number is already sorted.
            }
            int pivot = array[right];
            int next = left;
            // Move larger values to the left of the pivot.
            for (int i = left; i < right; i++) {
                if (array[i] > pivot) {
                    swap(array, next, i);
                    next++;
                }
            }
            swap(array, next, right); // The pivot is now in its final position.
            quickSort(array, left, next - 1);
            quickSort(array, next + 1, right);
        }

        private void swap(int[] array, int a, int b) {
            int saved = array[a];
            array[a] = array[b];
            array[b] = saved;
        }
    }

    static class MergeSort implements Sortable {
        @Override
        public void sort(int[] array) {
            if (array.length < 2) {
                return;
            }
            // Split the array and sort each half using the same method.
            int middle = array.length / 2;
            int[] left = Arrays.copyOfRange(array, 0, middle);
            int[] right = Arrays.copyOfRange(array, middle, array.length);
            sort(left);
            sort(right);
            merge(array, left, right);
        }

        private void merge(int[] array, int[] left, int[] right) {
            int i = 0;
            int j = 0;
            int k = 0;
            // Copy the larger front value into the next position.
            while (i < left.length && j < right.length) {
                if (left[i] >= right[j]) {
                    array[k++] = left[i++];
                } else {
                    array[k++] = right[j++];
                }
            }
            while (i < left.length) {
                array[k++] = left[i++];
            }
            while (j < right.length) {
                array[k++] = right[j++];
            }
        }
    }

    public static void main(String[] args) {
        int[] first = {4, 2, 5, 2, 1};
        int[] second = first.clone(); // Both algorithms get the same starting values.
        Sortable quick = new QuickSort();
        Sortable merge = new MergeSort();
        quick.sort(first);
        merge.sort(second);
        System.out.println("Quick sort: " + Arrays.toString(first));
        System.out.println("Merge sort: " + Arrays.toString(second));
    }
}
