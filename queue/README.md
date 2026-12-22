# queue

Standalone Java FIFO queue backed by `linkedlist.LinkedList<T>` (defaults to `SinglyLinkedList<T>`).

## Files
- `Queue.java` — `Queue<T> implements Iterable<T>` backed by `linkedlist.LinkedList<T>`
- `QueueTest.java` — JUnit 5 tests

## API (`Queue<T>`)
| Method | Complexity | Notes |
|---|---|---|
| `enqueue(T)` | O(1) | Delegates to `addLast` |
| `dequeue()` | O(1) | Delegates to `removeFirst`; throws `NoSuchElementException` when empty |
| `peek()` | O(1) | Delegates to `getFirst`; throws `NoSuchElementException` when empty |
| `contains(T)` | O(n) | Supports `null` values |
| `size()` / `isEmpty()` / `clear()` | O(1) | — |
| `toArray()` | O(n) | Returns `Object[]` from front to back |
| `iterator()` | O(1) step | Iterates from front to back |

## Usage
```java
Queue<Integer> queue = new Queue<>();
queue.enqueue(1);
queue.enqueue(2);
int first = queue.dequeue(); // 1

// Or supply any LinkedList<T> implementation:
Queue<String> custom = new Queue<>(new linkedlist.CircularSinglyLinkedList<>());
```

## Run Tests
```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out linkedlist\*.java queue\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class queue.QueueTest
```
