package searching;

import java.util.Objects;

public final class Searching {
    private Searching() {}

    public static <T> int linearSearch(T[] arr, T target) {
        if (arr == null) return -1;
        for (int i = 0; i < arr.length; i++) {
            if (Objects.equals(arr[i], target)) return i;
        }
        return -1;
    }

    public static <T extends Comparable<T>> int binarySearch(T[] arr, T target) {
        if (arr == null || target == null) return -1;
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int cmp = arr[mid].compareTo(target);
            if (cmp == 0) return mid;
            if (cmp < 0) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }
}
