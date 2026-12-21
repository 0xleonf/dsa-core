package tree;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BinaryTreeTest {

    @Test void testEmptyTree() {
        BinaryTree<Integer> tree = new BinaryTree<>();
        assertTrue(tree.isEmpty());
        assertEquals(0, tree.size());
        assertEquals(-1, tree.height());
        assertArrayEquals(new Object[]{}, tree.dfsPreOrder());
        assertArrayEquals(new Object[]{}, tree.dfsInOrder());
        assertArrayEquals(new Object[]{}, tree.dfsPostOrder());
        assertArrayEquals(new Object[]{}, tree.bfs());
    }

    @Test void testSingleNode() {
        BinaryTree<Integer> tree = new BinaryTree<>(1);
        assertFalse(tree.isEmpty());
        assertEquals(1, tree.size());
        assertEquals(0, tree.height());
        assertEquals(1, tree.getRoot().getValue());
        assertArrayEquals(new Object[]{1}, tree.bfs());
    }

    @Test void testInsertLeftRight() {
        BinaryTree<Integer> tree = new BinaryTree<>(1);
        BinaryTree.Node<Integer> root = tree.getRoot();
        tree.insertLeft(root, 2);
        tree.insertRight(root, 3);
        assertEquals(3, tree.size());
        assertEquals(2, root.getLeft().getValue());
        assertEquals(3, root.getRight().getValue());
    }

    @Test void testDfsPreOrder() {
        assertArrayEquals(new Object[]{1, 2, 4, 5, 3, 6, 7}, buildSampleTree().dfsPreOrder());
    }

    @Test void testDfsInOrder() {
        assertArrayEquals(new Object[]{4, 2, 5, 1, 6, 3, 7}, buildSampleTree().dfsInOrder());
    }

    @Test void testDfsPostOrder() {
        assertArrayEquals(new Object[]{4, 5, 2, 6, 7, 3, 1}, buildSampleTree().dfsPostOrder());
    }

    @Test void testBfs() {
        assertArrayEquals(new Object[]{1, 2, 3, 4, 5, 6, 7}, buildSampleTree().bfs());
    }

    @Test void testForEachPreOrder() {
        BinaryTree<Integer> tree = buildSampleTree();
        Object[] result = new Object[tree.size()];
        int[] i = {0};
        tree.forEachPreOrder(v -> result[i[0]++] = v);
        assertArrayEquals(new Object[]{1, 2, 4, 5, 3, 6, 7}, result);
    }

    @Test void testForEachInOrderAndPostOrder() {
        BinaryTree<Integer> tree = buildSampleTree();
        Object[] in = new Object[tree.size()];
        int[] i = {0};
        tree.forEachInOrder(v -> in[i[0]++] = v);
        assertArrayEquals(new Object[]{4, 2, 5, 1, 6, 3, 7}, in);

        Object[] post = new Object[tree.size()];
        int[] j = {0};
        tree.forEachPostOrder(v -> post[j[0]++] = v);
        assertArrayEquals(new Object[]{4, 5, 2, 6, 7, 3, 1}, post);
    }

    @Test void testHeightAndSize() {
        BinaryTree<Integer> tree = buildSampleTree();
        assertEquals(2, tree.height());
        assertEquals(7, tree.size());
    }

    @Test void testInsertNullThrows() {
        BinaryTree<Integer> tree = new BinaryTree<>(1);
        assertThrows(IllegalArgumentException.class, () -> tree.insertLeft(null, 2));
        assertThrows(IllegalArgumentException.class, () -> tree.insertRight(null, 3));
    }

    private BinaryTree<Integer> buildSampleTree() {
        BinaryTree.Node<Integer> root = new BinaryTree.Node<>(1);
        BinaryTree.Node<Integer> n2 = new BinaryTree.Node<>(2);
        BinaryTree.Node<Integer> n3 = new BinaryTree.Node<>(3);
        BinaryTree.Node<Integer> n4 = new BinaryTree.Node<>(4);
        BinaryTree.Node<Integer> n5 = new BinaryTree.Node<>(5);
        BinaryTree.Node<Integer> n6 = new BinaryTree.Node<>(6);
        BinaryTree.Node<Integer> n7 = new BinaryTree.Node<>(7);
        root.setLeft(n2); root.setRight(n3);
        n2.setLeft(n4); n2.setRight(n5);
        n3.setLeft(n6); n3.setRight(n7);
        return new BinaryTree<>(root);
    }
}
