# `searching`

Standalone Java generic searching utility class with zero runtime dependencies and no built-in `java.util` collection types.

> Part of [dsa-core](../README.md).

## Files

| File | Description |
|---|---|
| `Searching.java` | Non-instantiable utility class with `linearSearch` and `binarySearch` |
| `SearchingTest.java` | JUnit 5 test suite |

---

## API Documentation

### Class `searching.Searching`

```java
public final class Searching
```

Non-instantiable utility class (`private Searching()`). Both methods return a zero-based index or `-1` if the target is not found.

#### Methods

| Signature | Parameters | Returns | Time | Space | Precondition & Notes |
|---|---|---|---|---|---|
| `public static <T> int linearSearch(T[] arr, T target)` | `arr` — array to search; `target` — value to find (may be `null`) | `int` | O(n) | O(1) | Works on any array (sorted or unsorted). Null-safe for both elements and `target` via `Objects.equals`. Returns `-1` if `arr == null` or not found. |
| `public static <T extends Comparable<T>> int binarySearch(T[] arr, T target)` | `arr` — sorted array to search; `target` — value to find | `int` | O(log n) | O(1) | Iterative. `arr` must be sorted in ascending order. Returns `-1` if `arr == null`, `target == null`, or not found. |

---

## Error & Null-Safety Contracts

| Condition | Behavior |
|---|---|
| `linearSearch(null, target)` | Returns `-1` |
| `linearSearch(arr, null)` | Supported; returns index of first `null` element or `-1` |
| `binarySearch(null, target)` | Returns `-1` |
| `binarySearch(arr, null)` | Returns `-1` |
| `binarySearch(arr, target)` when a compared element in `arr` is `null` | Throws `NullPointerException` during `compareTo` |

---

## Usage

```java
import searching.Searching;

Integer[] unsorted = {7, 2, null, 9};
int a = Searching.linearSearch(unsorted, null); // 2

Integer[] sorted = {1, 3, 5, 7, 9, 11};
int b = Searching.binarySearch(sorted, 7);      // 3
int c = Searching.binarySearch(sorted, 4);      // -1
```

## Run Tests

```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out searching\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class searching.SearchingTest
```
