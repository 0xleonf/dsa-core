# `stack`

Standalone Java LIFO (Last-In, First-Out) stack backed by `linkedlist.LinkedList<T>` (defaults to `linkedlist.SinglyLinkedList<T>`).

> Part of [dsa-core](../README.md).

## Files

| File | Description |
|---|---|
| `Stack.java` | Generic `Stack<T> implements Iterable<T>` |
| `StackTest.java` | JUnit 5 test suite |

**Dependencies:** `linkedlist.LinkedList<T>`, `linkedlist.SinglyLinkedList<T>`.

---

## API Documentation

### Class `stack.Stack<T>`

```java
public class Stack<T> implements Iterable<T>
```

#### Constructors

| Signature | Parameters | Description | Throws |
|---|---|---|---|
| `public Stack()` | — | Creates an empty stack backed by a `SinglyLinkedList<T>`. | — |
| `public Stack(LinkedList<T> backingList)` | `backingList` — custom `LinkedList<T>` implementation to delegate operations to | Creates a stack backed by the supplied list. | `NullPointerException` if `backingList` is `null` |

#### Methods

| Signature | Parameters | Returns | Time | Description | Throws |
|---|---|---|---|---|---|
| `public void push(T value)` | `value` — element to push (may be `null`) | `void` | O(1) | Pushes `value` onto the top of the stack (delegates to `addFirst`). | — |
| `public T pop()` | — | `T` | O(1) | Removes and returns the top element (delegates to `removeFirst`). | `NoSuchElementException` if stack is empty |
| `public T peek()` | — | `T` | O(1) | Returns the top element without removing it (delegates to `getFirst`). | `NoSuchElementException` if stack is empty |
| `public boolean contains(T value)` | `value` — element to search for (may be `null`) | `boolean` | O(n) | Returns `true` if `value` is in the stack. | — |
| `public int size()` | — | `int` | O(1) | Returns the number of elements in the stack. | — |
| `public boolean isEmpty()` | — | `boolean` | O(1) | Returns `true` if the stack contains no elements. | — |
| `public void clear()` | — | `void` | O(1) | Removes all elements from the stack. | — |
| `public Object[] toArray()` | — | `Object[]` | O(n) | Returns elements in top-to-bottom order. | — |
| `public Iterator<T> iterator()` | — | `Iterator<T>` | O(1) step | Returns an iterator from top to bottom. `next()` throws `NoSuchElementException` when exhausted. | — |
| `public String toString()` | — | `String` | O(n) | Delegates to the backing list's `toString()`. | — |

---

## Error & Null-Safety Contracts

| Condition | Behavior |
|---|---|
| `new Stack<>(null)` | Throws `NullPointerException("Backing list cannot be null")` |
| `pop()` / `peek()` on empty stack | Throws `NoSuchElementException` |
| `null` elements pushed or searched | Supported via backing `LinkedList<T>` (`Objects.equals`) |
| `iterator().next()` when exhausted | Throws `NoSuchElementException` |

---

## Usage

```java
import stack.Stack;
import linkedlist.DoublyLinkedList;

Stack<Integer> stack = new Stack<>();
stack.push(1);
stack.push(2);
int top = stack.peek(); // 2
int out = stack.pop();  // 2

// Supply any LinkedList<T> implementation:
Stack<String> custom = new Stack<>(new DoublyLinkedList<>());
```

## Run Tests

```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out linkedlist\*.java stack\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class stack.StackTest
```
