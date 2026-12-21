# tree

Standalone Java binary tree library (no built-in `java.util` data structures).

## Files
- `BinaryTree.java` — generic `BinaryTree<T>` and `BinaryTree.Node<T>`
- `BinaryTreeTest.java` — JUnit 5 tests

## API (`BinaryTree<T>`)
| Method | Traversal / Behavior |
|---|---|
| `insertLeft(Node<T>, T)` / `insertRight(Node<T>, T)` | Throws `IllegalArgumentException` if parent is `null` |
| `dfsPreOrder()` / `forEachPreOrder(Consumer<T>)` | Root → Left → Right |
| `dfsInOrder()` / `forEachInOrder(Consumer<T>)` | Left → Root → Right |
| `dfsPostOrder()` / `forEachPostOrder(Consumer<T>)` | Left → Right → Root |
| `bfs()` | Level-order using fixed-size array queue |
| `height()` / `size()` / `isEmpty()` | Empty tree: `height() == -1`, `size() == 0` |
| `toString()` | Printable tree diagram |

All traversal return methods produce `Object[]`.

## Usage
```java
BinaryTree<Integer> tree = new BinaryTree<>(1);
tree.insertLeft(tree.getRoot(), 2);
tree.insertRight(tree.getRoot(), 3);
Object[] inOrder = tree.dfsInOrder(); // [2, 1, 3]
```

## Run Tests
```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out tree\*.java
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute -cp out --select-class tree.BinaryTreeTest
```
