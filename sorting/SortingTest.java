package sorting;

import org.junit.jupiter.api.Test;
import java.util.function.Consumer;
import static org.junit.jupiter.api.Assertions.*;

class SortingTest {

    @Test void testBubbleSort() { verifyAll(Sorting::bubbleSort); }
    @Test void testInsertionSort() { verifyAll(Sorting::insertionSort); }
    @Test void testSelectionSort() { verifyAll(Sorting::selectionSort); }
    @Test void testShellSort() { verifyAll(Sorting::shellSort); }
    @Test void testMergeSort() { verifyAll(Sorting::mergeSort); }
    @Test void testQuickSort() { verifyAll(Sorting::quickSort); }

    private void verifyAll(Consumer<Integer[]> sort) {
        sort.accept(null);

        Integer[] empty = {};
        sort.accept(empty);
        assertArrayEquals(new Integer[]{}, empty);

        Integer[] single = {42};
        sort.accept(single);
        assertArrayEquals(new Integer[]{42}, single);

        Integer[] sorted = {1, 2, 3, 4, 5};
        sort.accept(sorted);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, sorted);

        Integer[] reversed = {5, 4, 3, 2, 1};
        sort.accept(reversed);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, reversed);

        Integer[] dups = {3, 1, 2, 1, 3, 2, 0};
        sort.accept(dups);
        assertArrayEquals(new Integer[]{0, 1, 1, 2, 2, 3, 3}, dups);

        Integer[] random = {64, 25, 12, 22, 11, -5, 90, 0};
        sort.accept(random);
        assertArrayEquals(new Integer[]{-5, 0, 11, 12, 22, 25, 64, 90}, random);
    }

    @Test void testStrings() {
        String[] arr = {"pear", "apple", "orange", "banana"};
        Sorting.mergeSort(arr);
        assertArrayEquals(new String[]{"apple", "banana", "orange", "pear"}, arr);

        String[] arr2 = {"pear", "apple", "orange", "banana"};
        Sorting.quickSort(arr2);
        assertArrayEquals(new String[]{"apple", "banana", "orange", "pear"}, arr2);
    }
}
