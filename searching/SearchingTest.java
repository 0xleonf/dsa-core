package searching;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SearchingTest {

    @Test void testLinearSearch() {
        assertEquals(-1, Searching.linearSearch(null, 1));
        assertEquals(-1, Searching.linearSearch(new Integer[]{}, 1));
        assertEquals(0, Searching.linearSearch(new Integer[]{5}, 5));
        assertEquals(-1, Searching.linearSearch(new Integer[]{5}, 9));

        Integer[] arr = {4, 2, null, 7, 2, 9};
        assertEquals(0, Searching.linearSearch(arr, 4));
        assertEquals(2, Searching.linearSearch(arr, null));
        assertEquals(1, Searching.linearSearch(arr, 2));
        assertEquals(5, Searching.linearSearch(arr, 9));
        assertEquals(-1, Searching.linearSearch(arr, 99));
    }

    @Test void testBinarySearch() {
        assertEquals(-1, Searching.binarySearch(null, 1));
        assertEquals(-1, Searching.binarySearch(new Integer[]{1, 2, 3}, null));
        assertEquals(-1, Searching.binarySearch(new Integer[]{}, 1));
        assertEquals(0, Searching.binarySearch(new Integer[]{5}, 5));
        assertEquals(-1, Searching.binarySearch(new Integer[]{5}, 9));

        Integer[] sorted = {1, 3, 5, 7, 9, 11, 13};
        assertEquals(0, Searching.binarySearch(sorted, 1));
        assertEquals(3, Searching.binarySearch(sorted, 7));
        assertEquals(6, Searching.binarySearch(sorted, 13));
        assertEquals(-1, Searching.binarySearch(sorted, 0));
        assertEquals(-1, Searching.binarySearch(sorted, 6));
        assertEquals(-1, Searching.binarySearch(sorted, 20));

        String[] words = {"apple", "banana", "orange", "pear"};
        assertEquals(2, Searching.binarySearch(words, "orange"));
        assertEquals(-1, Searching.binarySearch(words, "grape"));
    }
}
