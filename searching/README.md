# searching

Standalone Java generic searching algorithms (no built-in `java.util` data structures).

## Files
- `Searching.java` — static methods `linearSearch` and `binarySearch`
- `SearchingTest.java` — JUnit 5 tests

## Algorithms
| Method | Time | Requirement | Notes |
|---|---|---|---|
| `linearSearch(T[], T)` | O(n) | Any array | Null-safe target & elements (`Objects.equals`) |
| `binarySearch(T[], T)` | O(log n) | Sorted array | Iterative, returns `-1` if `null` or not found |

## Usage
```java
Integer[] arr = {1, 3, 5, 7, 9};
int idx = Searching.binarySearch(arr, 7); // 3
```

## Run Tests
```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out searching\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class searching.SearchingTest
```
