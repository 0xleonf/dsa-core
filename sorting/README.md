# `sorting`

Standalone Java generic sorting utility class with zero runtime dependencies and no built-in `java.util` collection types.

> Part of [dsa-core](../README.md).

## Files

| File | Description |
|---|---|
| `Sorting.java` | Non-instantiable utility class with 6 static in-place sorting algorithms |
| `SortingTest.java` | JUnit 5 test suite |

---

## API Documentation

### Class `sorting.Sorting`

```java
public final class Sorting
```

Non-instantiable utility class (`private Sorting()`). All methods sort arrays **in place** in ascending natural order (`Comparable<T>`).

#### Methods

| Signature | Best | Average | Worst | Extra Space | Stable | Implementation Detail |
|---|---|---|---|---|---|---|
| `public static <T extends Comparable<T>> void bubbleSort(T[] arr)` | O(n) | O(n²) | O(n²) | O(1) | Yes | Early-exit `swapped` flag |
| `public static <T extends Comparable<T>> void insertionSort(T[] arr)` | O(n) | O(n²) | O(n²) | O(1) | Yes | Shift-based insertion |
| `public static <T extends Comparable<T>> void selectionSort(T[] arr)` | O(n²) | O(n²) | O(n²) | O(1) | No | At most `n - 1` swaps |
| `public static <T extends Comparable<T>> void shellSort(T[] arr)` | O(n log n) | O(n^1.5) | O(n²) | O(1) | No | Halving gap sequence (`n / 2`) |
| `public static <T extends Comparable<T>> void mergeSort(T[] arr)` | O(n log n) | O(n log n) | O(n log n) | O(n) | Yes | Single auxiliary array allocated once |
| `public static <T extends Comparable<T>> void quickSort(T[] arr)` | O(n log n) | O(n log n) | O(n²) | O(log n) | No | Hoare-style partition with middle pivot |

**Parameters (all methods):**
- `arr` — array of `Comparable<T>` elements to sort in place.

**Return value (all methods):**
- `void` (mutates `arr` in place).

---

## Error & Null-Safety Contracts

| Condition | Behavior |
|---|---|
| `arr == null` or `arr.length <= 1` | No-op return |
| Any element in `arr` is `null` when `arr.length > 1` | Throws `NullPointerException` during `compareTo` |

---

## Usage

```java
import sorting.Sorting;

Integer[] nums = {5, 2, 9, 1, 5, 6};
Sorting.mergeSort(nums); // [1, 2, 5, 5, 6, 9]

String[] words = {"pear", "apple", "orange", "banana"};
Sorting.quickSort(words); // ["apple", "banana", "orange", "pear"]
```

## Run Tests

```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out sorting\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class sorting.SortingTest
```
