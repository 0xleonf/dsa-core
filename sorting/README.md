# sorting

Standalone Java generic sorting algorithms (no built-in `java.util` data structures).

## Files
- `Sorting.java` — static methods for `<T extends Comparable<T>> void sort(T[] arr)`
- `SortingTest.java` — JUnit 5 tests

## Algorithms
| Method | Best | Average | Worst | Space | Notes |
|---|---|---|---|---|---|
| `bubbleSort(T[])` | O(n) | O(n²) | O(n²) | O(1) | Early-exit if no swaps |
| `insertionSort(T[])` | O(n) | O(n²) | O(n²) | O(1) | Stable |
| `selectionSort(T[])` | O(n²) | O(n²) | O(n²) | O(1) | Minimal swaps |
| `shellSort(T[])` | O(n log n) | O(n^1.5) | O(n²) | O(1) | Gap sequence `n/2` |
| `mergeSort(T[])` | O(n log n) | O(n log n) | O(n log n) | O(n) | Stable, single aux array |
| `quickSort(T[])` | O(n log n) | O(n log n) | O(n²) | O(log n) | Middle pivot |

Safely returns on `null` or length `<= 1`. Assumes non-null elements.

## Usage
```java
Integer[] arr = {5, 2, 9, 1};
Sorting.mergeSort(arr); // [1, 2, 5, 9]
```

## Run Tests
```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out sorting\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class sorting.SortingTest
```
