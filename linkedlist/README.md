# `linkedlist`

Standalone Java linked list library with zero runtime dependencies and no built-in `java.util` collection types.

> Part of [dsa-core](../README.md).

## Files

| File | Description |
|---|---|
| `LinkedList.java` | Shared `LinkedList<T> extends Iterable<T>` interface |
| `SinglyLinkedList.java` | Singly linked list (`head` and `tail` pointers) |
| `DoublyLinkedList.java` | Doubly linked list (`head` and `tail` pointers) |
| `CircularSinglyLinkedList.java` | Circular singly linked list (`tail` pointer; `tail.next` is head) |
| `CircularDoublyLinkedList.java` | Circular doubly linked list (`head` pointer; `head.prev` is tail) |
| `LinkedListTest.java` | JUnit 5 test suite |

> **Name collision note:** `linkedlist.LinkedList` shares its simple name with `java.util.LinkedList`. Import only `linkedlist.LinkedList` or use the fully qualified name when both appear in the same file.

---

## API Documentation

### Interface `linkedlist.LinkedList<T>`

```java
public interface LinkedList<T> extends Iterable<T>
```

Common contract implemented by all four list classes. Supports `null` elements (matched via `Objects.equals`) and enhanced `for-each` loops.

#### Methods

| Signature | Parameters | Returns | Description | Throws |
|---|---|---|---|---|
| `void addFirst(T value)` | `value` — element to insert (may be `null`) | `void` | Inserts `value` at the front of the list (index `0`). | — |
| `void addLast(T value)` | `value` — element to insert (may be `null`) | `void` | Appends `value` to the end of the list (index `size`). | — |
| `void addAt(int index, T value)` | `index` — position in `[0, size]`; `value` — element to insert | `void` | Inserts `value` at the specified index, shifting subsequent elements right. | `IndexOutOfBoundsException` if `index < 0 \|\| index > size` |
| `T removeFirst()` | — | `T` | Removes and returns the first element. | `NoSuchElementException` if list is empty |
| `T removeLast()` | — | `T` | Removes and returns the last element. | `NoSuchElementException` if list is empty |
| `T removeAt(int index)` | `index` — position in `[0, size - 1]` | `T` | Removes and returns the element at `index`. | `IndexOutOfBoundsException` if `index < 0 \|\| index >= size` |
| `T get(int index)` | `index` — position in `[0, size - 1]` | `T` | Returns the element at `index` without removing it. | `IndexOutOfBoundsException` if `index < 0 \|\| index >= size` |
| `T getFirst()` | — | `T` | Returns the first element without removing it. | `NoSuchElementException` if list is empty |
| `T getLast()` | — | `T` | Returns the last element without removing it. | `NoSuchElementException` if list is empty |
| `int indexOf(T value)` | `value` — element to search for (may be `null`) | `int` | Returns the zero-based index of the first matching element, or `-1` if absent. | — |
| `boolean contains(T value)` | `value` — element to search for (may be `null`) | `boolean` | Returns `true` if `value` is present in the list. | — |
| `int size()` | — | `int` | Returns the current number of elements. | — |
| `boolean isEmpty()` | — | `boolean` | Returns `true` if `size() == 0`. | — |
| `void clear()` | — | `void` | Removes all elements and resets `size` to `0`. | — |
| `void reverse()` | — | `void` | Reverses the list order in place. No-op when `size <= 1`. | — |
| `Object[] toArray()` | — | `Object[]` | Returns a new array containing all elements from front to back. | — |
| `Iterator<T> iterator()` | — | `Iterator<T>` | Returns a forward iterator over the elements. `next()` throws `NoSuchElementException` when exhausted. | — |

---

### Implementations & Constructors

All four classes provide a public default (no-argument) constructor creating an empty list:

- `new SinglyLinkedList<>()`
- `new DoublyLinkedList<>()`
- `new CircularSinglyLinkedList<>()`
- `new CircularDoublyLinkedList<>()`

#### Implementation-Specific Methods

| Class | Method Signature | Returns | Time | Description |
|---|---|---|---|---|
| `DoublyLinkedList<T>` | `public Object[] toArrayReverse()` | `Object[]` | O(n) | Returns a new array containing all elements from tail to head. |
| `CircularSinglyLinkedList<T>` | `public void rotate()` | `void` | O(1) | Advances `tail` to `tail.next`, moving the current head to the back. No-op when empty. |
| `CircularDoublyLinkedList<T>` | `public void rotateForward()` | `void` | O(1) | Advances `head` to `head.next`, shifting the front element to the back. No-op when empty. |
| `CircularDoublyLinkedList<T>` | `public void rotateBackward()` | `void` | O(1) | Moves `head` to `head.prev`, bringing the back element to the front. No-op when empty. |
| `CircularDoublyLinkedList<T>` | `public Object[] toArrayReverse()` | `Object[]` | O(n) | Returns a new array containing all elements from tail (`head.prev`) to head. |

#### `toString()` Formats

| Class | Empty | Non-empty Example |
|---|---|---|
| `SinglyLinkedList<T>` | `[]` | `[1 -> 2 -> 3]` |
| `DoublyLinkedList<T>` | `[]` | `[1 <-> 2 <-> 3]` |
| `CircularSinglyLinkedList<T>` | `[]` | `[1 -> 2 -> 3 (cycle)]` |
| `CircularDoublyLinkedList<T>` | `[]` | `[1 <-> 2 <-> 3 (cycle)]` |

---

### Time Complexity Comparison

| Method | `SinglyLinkedList` | `DoublyLinkedList` | `CircularSinglyLinkedList` | `CircularDoublyLinkedList` |
|---|---|---|---|---|
| `addFirst(T)` | O(1) | O(1) | O(1) | O(1) |
| `addLast(T)` | O(1) | O(1) | O(1) | O(1) |
| `addAt(int, T)` | O(n) | O(n)* | O(n) | O(n)* |
| `removeFirst()` | O(1) | O(1) | O(1) | O(1) |
| `removeLast()` | O(n) | O(1) | O(n) | O(1) |
| `removeAt(int)` | O(n) | O(n)* | O(n) | O(n)* |
| `get(int)` | O(n) | O(n)* | O(n) | O(n)* |
| `getFirst()` / `getLast()` | O(1) | O(1) | O(1) | O(1) |
| `indexOf(T)` / `contains(T)` | O(n) | O(n) | O(n) | O(n) |
| `reverse()` | O(n) | O(n) | O(n) | O(n) |
| `clear()` / `size()` / `isEmpty()` | O(1) | O(1) | O(1) | O(1) |
| `toArray()` | O(n) | O(n) | O(n) | O(n) |
| `iterator()` step | O(1) | O(1) | O(1) | O(1) |

*\*`DoublyLinkedList` and `CircularDoublyLinkedList` traverse from the closer end (`index < size / 2`).*

---

## Error & Null-Safety Contracts

| Condition | Behavior |
|---|---|
| `removeFirst()` / `removeLast()` / `getFirst()` / `getLast()` on empty list | Throws `NoSuchElementException("List is empty")` |
| `get(index)` / `removeAt(index)` with `index < 0 \|\| index >= size` | Throws `IndexOutOfBoundsException` |
| `addAt(index, value)` with `index < 0 \|\| index > size` | Throws `IndexOutOfBoundsException` |
| `iterator().next()` when no elements remain | Throws `NoSuchElementException` |
| `null` values in list or lookup | Supported (`Objects.equals`) |

---

## Usage

```java
import linkedlist.CircularDoublyLinkedList;
import linkedlist.DoublyLinkedList;
import linkedlist.LinkedList;

LinkedList<Integer> list = new DoublyLinkedList<>();
list.addLast(1);
list.addFirst(0);
list.addAt(2, 2);
list.reverse();
Object[] forward = list.toArray();                                   // [2, 1, 0]
Object[] reverse = ((DoublyLinkedList<Integer>) list).toArrayReverse(); // [0, 1, 2]

CircularDoublyLinkedList<String> ring = new CircularDoublyLinkedList<>();
ring.addLast("A");
ring.addLast("B");
ring.addLast("C");
ring.rotateForward();  // ["B", "C", "A"]
ring.rotateBackward(); // ["A", "B", "C"]
```

## Run Tests

```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out linkedlist\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class linkedlist.LinkedListTest
```
