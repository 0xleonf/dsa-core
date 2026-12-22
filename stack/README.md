# stack

Standalone Java LIFO stack backed by `linkedlist.LinkedList<T>` (defaults to `SinglyLinkedList<T>`).

## Files
- `Stack.java` — `Stack<T> implements Iterable<T>` backed by `linkedlist.LinkedList<T>`
- `StackTest.java` — JUnit 5 tests

## API (`Stack<T>`)
| Method | Complexity | Notes |
|---|---|---|
| `push(T)` | O(1) | Delegates to `addFirst` |
| `pop()` | O(1) | Delegates to `removeFirst`; throws `NoSuchElementException` when empty |
| `peek()` | O(1) | Delegates to `getFirst`; throws `NoSuchElementException` when empty |
| `contains(T)` | O(n) | Supports `null` values |
| `size()` / `isEmpty()` / `clear()` | O(1) | — |
| `toArray()` | O(n) | Returns `Object[]` from top to bottom |
| `iterator()` | O(1) step | Iterates from top to bottom |

## Usage
```java
Stack<Integer> stack = new Stack<>();
stack.push(1);
stack.push(2);
int top = stack.pop(); // 2

// Or supply any LinkedList<T> implementation:
Stack<String> custom = new Stack<>(new linkedlist.DoublyLinkedList<>());
```

## Run Tests
```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out linkedlist\*.java stack\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class stack.StackTest
```
