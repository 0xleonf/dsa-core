# `tree`

Standalone Java binary tree library with zero runtime dependencies and no built-in `java.util` collection types.

> Part of [dsa-core](../README.md).

## Files

| File | Description |
|---|---|
| `BinaryTree.java` | Generic `BinaryTree<T>` and nested `BinaryTree.Node<T>` |
| `BinaryTreeTest.java` | JUnit 5 test suite |

---

## API Documentation

### Class `tree.BinaryTree<T>`

```java
public class BinaryTree<T>
```

#### Constructors

| Signature | Parameters | Description |
|---|---|---|
| `public BinaryTree()` | — | Creates an empty tree (`root == null`). |
| `public BinaryTree(T rootValue)` | `rootValue` — value for the root node | Creates a single-node tree with root value `rootValue`. |
| `public BinaryTree(Node<T> root)` | `root` — existing root node (may be `null`) | Wraps an existing node hierarchy as the tree. |

#### Methods

| Signature | Parameters | Returns | Time | Space | Description | Throws |
|---|---|---|---|---|---|---|
| `public Node<T> getRoot()` | — | `Node<T>` | O(1) | O(1) | Returns the root node, or `null` if empty. | — |
| `public void setRoot(Node<T> root)` | `root` — new root node (may be `null`) | `void` | O(1) | O(1) | Replaces the root node of the tree. | — |
| `public boolean isEmpty()` | — | `boolean` | O(1) | O(1) | Returns `true` if `root == null`. | — |
| `public void insertLeft(Node<T> parent, T value)` | `parent` — target node; `value` — child value | `void` | O(1) | O(1) | Sets `parent.left` to a new `Node<>(value)`, replacing any existing left child. | `IllegalArgumentException` if `parent` is `null` |
| `public void insertRight(Node<T> parent, T value)` | `parent` — target node; `value` — child value | `void` | O(1) | O(1) | Sets `parent.right` to a new `Node<>(value)`, replacing any existing right child. | `IllegalArgumentException` if `parent` is `null` |
| `public Object[] dfsPreOrder()` | — | `Object[]` | O(n) | O(n) | Returns node values in pre-order (Root → Left → Right). | — |
| `public Object[] dfsInOrder()` | — | `Object[]` | O(n) | O(n) | Returns node values in in-order (Left → Root → Right). | — |
| `public Object[] dfsPostOrder()` | — | `Object[]` | O(n) | O(n) | Returns node values in post-order (Left → Right → Root). | — |
| `public Object[] bfs()` | — | `Object[]` | O(n) | O(n) | Returns node values in level-order using a fixed-size array queue. | — |
| `public void forEachPreOrder(Consumer<T> action)` | `action` — callback invoked per value | `void` | O(n) | O(h) | Visits each node in pre-order (Root → Left → Right). | `NullPointerException` if `action` is `null` and tree is non-empty |
| `public void forEachInOrder(Consumer<T> action)` | `action` — callback invoked per value | `void` | O(n) | O(h) | Visits each node in in-order (Left → Root → Right). | `NullPointerException` if `action` is `null` and tree is non-empty |
| `public void forEachPostOrder(Consumer<T> action)` | `action` — callback invoked per value | `void` | O(n) | O(h) | Visits each node in post-order (Left → Right → Root). | `NullPointerException` if `action` is `null` and tree is non-empty |
| `public int height()` | — | `int` | O(n) | O(h) | Returns the height of the tree (`-1` if empty, `0` for a single node). | — |
| `public int size()` | — | `int` | O(n) | O(h) | Returns the total number of nodes in the tree. | — |
| `public String toString()` | — | `String` | O(n) | O(n) | Returns a Unicode box-drawing representation of the tree, or `"Empty"` if empty. | — |

*Where `n` is the number of nodes and `h` is the tree height.*

---

### Inner Class `tree.BinaryTree.Node<T>`

```java
public static class Node<T>
```

#### Constructors

| Signature | Parameters | Description |
|---|---|---|
| `public Node(T value)` | `value` — node value | Creates a leaf node with `left == null` and `right == null`. |
| `public Node(T value, Node<T> left, Node<T> right)` | `value` — node value; `left`, `right` — child nodes | Creates a node with the given value and children. |

#### Methods

| Signature | Returns | Description |
|---|---|---|
| `public T getValue()` | `T` | Returns the node's value. |
| `public Node<T> getLeft()` | `Node<T>` | Returns the left child, or `null`. |
| `public Node<T> getRight()` | `Node<T>` | Returns the right child, or `null`. |
| `public void setLeft(Node<T> left)` | `void` | Sets the left child reference. |
| `public void setRight(Node<T> right)` | `void` | Sets the right child reference. |

---

## Error & Null-Safety Contracts

| Condition | Behavior |
|---|---|
| `insertLeft(null, value)` / `insertRight(null, value)` | Throws `IllegalArgumentException("Parent cannot be null")` |
| `forEach*(null)` on a non-empty tree | Throws `NullPointerException` |
| `forEach*(null)` on an empty tree | No-op |
| `dfs*()` / `bfs()` on an empty tree | Returns empty `Object[0]` |
| `height()` on an empty tree | Returns `-1` |
| `toString()` on an empty tree | Returns `"Empty"` |

---

## Usage

```java
import tree.BinaryTree;

BinaryTree<Integer> tree = new BinaryTree<>(1);
tree.insertLeft(tree.getRoot(), 2);
tree.insertRight(tree.getRoot(), 3);

Object[] pre  = tree.dfsPreOrder();  // [1, 2, 3]
Object[] in   = tree.dfsInOrder();   // [2, 1, 3]
Object[] post = tree.dfsPostOrder(); // [2, 3, 1]
Object[] bfs  = tree.bfs();          // [1, 2, 3]

tree.forEachInOrder(System.out::println);
```

## Run Tests

```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out tree\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class tree.BinaryTreeTest
```
