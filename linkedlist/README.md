# linkedlist

Standalone Java linked list library (no built-in `java.util` data structures).

## Files
- `LinkedList.java` — shared `LinkedList<T> extends Iterable<T>` interface
- `SinglyLinkedList.java` — `head` + `tail`
- `DoublyLinkedList.java` — `head` + `tail`, adds `toArrayReverse()`
- `CircularSinglyLinkedList.java` — `tail` only, adds `rotate()`
- `CircularDoublyLinkedList.java` — `head` only, adds `rotateForward()`, `rotateBackward()`, `toArrayReverse()`
- `LinkedListTest.java` — JUnit 5 tests

## API (`LinkedList<T>`)
| Method | Notes |
|---|---|
| `addFirst(T)` / `addLast(T)` / `addAt(int, T)` | `addAt` throws `IndexOutOfBoundsException` if invalid |
| `removeFirst()` / `removeLast()` / `removeAt(int)` | Throws `NoSuchElementException` when empty |
| `get(int)` / `getFirst()` / `getLast()` | Returns element |
| `indexOf(T)` / `contains(T)` | Supports `null` values via `Objects.equals` |
| `reverse()` / `clear()` / `size()` / `isEmpty()` | In-place reverse |
| `toArray()` | Returns `Object[]` |
| `iterator()` | Supports for-each loop |

## Usage
```java
LinkedList<Integer> list = new DoublyLinkedList<>();
list.addLast(1);
list.addFirst(0);
list.addAt(2, 2);
Object[] arr = list.toArray(); // [0, 1, 2]
```

## Run Tests
```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out linkedlist\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class linkedlist.LinkedListTest
```
