# `queue`

Standalone Java FIFO (First-In, First-Out) queue backed by `linkedlist.LinkedList<T>` (defaults to `linkedlist.SinglyLinkedList<T>`).

> Part of [dsa-core](../README.md).

## Files

| File | Description |
|---|---|
| `Queue.java` | Generic `Queue<T> implements Iterable<T>` |
| `QueueTest.java` | JUnit 5 test suite |

**Dependencies:** `linkedlist.LinkedList<T>`, `linkedlist.SinglyLinkedList<T>`.

---

## API Documentation

### Class `queue.Queue<T>`

```java
public class Queue<T> implements Iterable<T>
```

#### Constructors

| Signature | Parameters | Description | Throws |
|---|---|---|---|
| `public Queue()` | — | Creates an empty queue backed by a `SinglyLinkedList<T>`. | — |
| `public Queue(LinkedList<T> backingList)` | `backingList` — custom `LinkedList<T>` implementation to delegate operations to | Creates a queue backed by the supplied list. | `NullPointerException` if `backingList` is `null` |

#### Methods

| Signature | Parameters | Returns | Time | Description | Throws |
|---|---|---|---|---|---|
| `public void enqueue(T value)` | `value` — element to append (may be `null`) | `void` | O(1) | Adds `value` to the back of the queue (delegates to `addLast`). | — |
| `public T dequeue()` | — | `T` | O(1) | Removes and returns the front element (delegates to `removeFirst`). | `NoSuchElementException` if queue is empty |
| `public T peek()` | — | `T` | O(1) | Returns the front element without removing it (delegates to `getFirst`). | `NoSuchElementException` if queue is empty |
| `public boolean contains(T value)` | `value` — element to search for (may be `null`) | `boolean` | O(n) | Returns `true` if `value` is in the queue. | — |
| `public int size()` | — | `int` | O(1) | Returns the number of elements in the queue. | — |
| `public boolean isEmpty()` | — | `boolean` | O(1) | Returns `true` if the queue contains no elements. | — |
| `public void clear()` | — | `void` | O(1) | Removes all elements from the queue. | — |
| `public Object[] toArray()` | — | `Object[]` | O(n) | Returns elements in front-to-back order. | — |
| `public Iterator<T> iterator()` | — | `Iterator<T>` | O(1) step | Returns an iterator from front to back. `next()` throws `NoSuchElementException` when exhausted. | — |
| `public String toString()` | — | `String` | O(n) | Delegates to the backing list's `toString()`. | — |

---

## Error & Null-Safety Contracts

| Condition | Behavior |
|---|---|
| `new Queue<>(null)` | Throws `NullPointerException("Backing list cannot be null")` |
| `dequeue()` / `peek()` on empty queue | Throws `NoSuchElementException` |
| `null` elements enqueued or searched | Supported via backing `LinkedList<T>` (`Objects.equals`) |
| `iterator().next()` when exhausted | Throws `NoSuchElementException` |

---

## Usage

```java
import queue.Queue;
import linkedlist.CircularSinglyLinkedList;

Queue<Integer> queue = new Queue<>();
queue.enqueue(1);
queue.enqueue(2);
int front = queue.peek();    // 1
int out   = queue.dequeue(); // 1

// Supply any LinkedList<T> implementation:
Queue<String> custom = new Queue<>(new CircularSinglyLinkedList<>());
```

## Run Tests

```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out linkedlist\*.java queue\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class queue.QueueTest
```
