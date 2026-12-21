package linkedlist;

import org.junit.jupiter.api.Test;
import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {

    @Test void testSinglyLinkedList() { testContract(new SinglyLinkedList<>()); }
    @Test void testDoublyLinkedList() { testContract(new DoublyLinkedList<>()); }
    @Test void testCircularSinglyLinkedList() { testContract(new CircularSinglyLinkedList<>()); }
    @Test void testCircularDoublyLinkedList() { testContract(new CircularDoublyLinkedList<>()); }

    @Test void testDoublyToArrayReverse() {
        DoublyLinkedList<Integer> dll = new DoublyLinkedList<>();
        assertArrayEquals(new Object[]{}, dll.toArrayReverse());
        dll.addLast(1); dll.addLast(2); dll.addLast(3); dll.addAt(1, 9);
        assertArrayEquals(new Object[]{1, 9, 2, 3}, dll.toArray());
        assertArrayEquals(new Object[]{3, 2, 9, 1}, dll.toArrayReverse());
        dll.removeAt(1);
        assertArrayEquals(new Object[]{3, 2, 1}, dll.toArrayReverse());
        dll.reverse();
        assertArrayEquals(new Object[]{3, 2, 1}, dll.toArray());
        assertArrayEquals(new Object[]{1, 2, 3}, dll.toArrayReverse());
    }

    @Test void testCircularSinglyRotate() {
        CircularSinglyLinkedList<Integer> csll = new CircularSinglyLinkedList<>();
        csll.rotate();
        assertTrue(csll.isEmpty());
        csll.addLast(1);
        csll.rotate();
        assertArrayEquals(new Object[]{1}, csll.toArray());
        csll.addLast(2); csll.addLast(3);
        csll.rotate();
        assertArrayEquals(new Object[]{2, 3, 1}, csll.toArray());
        csll.rotate(); csll.rotate();
        assertArrayEquals(new Object[]{1, 2, 3}, csll.toArray());
    }

    @Test void testCircularDoublyRotateAndReverse() {
        CircularDoublyLinkedList<Integer> cdll = new CircularDoublyLinkedList<>();
        cdll.rotateForward(); cdll.rotateBackward();
        assertTrue(cdll.isEmpty());
        cdll.addLast(1); cdll.addLast(2); cdll.addLast(3);
        cdll.rotateForward();
        assertArrayEquals(new Object[]{2, 3, 1}, cdll.toArray());
        assertArrayEquals(new Object[]{1, 3, 2}, cdll.toArrayReverse());
        cdll.rotateBackward();
        assertArrayEquals(new Object[]{1, 2, 3}, cdll.toArray());
        assertArrayEquals(new Object[]{3, 2, 1}, cdll.toArrayReverse());
        cdll.reverse();
        assertArrayEquals(new Object[]{3, 2, 1}, cdll.toArray());
        assertArrayEquals(new Object[]{1, 2, 3}, cdll.toArrayReverse());
    }

    @Test void testToStringFormats() {
        SinglyLinkedList<Integer> s = new SinglyLinkedList<>();
        DoublyLinkedList<Integer> d = new DoublyLinkedList<>();
        CircularSinglyLinkedList<Integer> cs = new CircularSinglyLinkedList<>();
        CircularDoublyLinkedList<Integer> cd = new CircularDoublyLinkedList<>();
        assertEquals("[]", s.toString());
        assertEquals("[]", d.toString());
        assertEquals("[]", cs.toString());
        assertEquals("[]", cd.toString());
        s.addLast(1); s.addLast(2);
        d.addLast(1); d.addLast(2);
        cs.addLast(1); cs.addLast(2);
        cd.addLast(1); cd.addLast(2);
        assertEquals("[1 -> 2]", s.toString());
        assertEquals("[1 <-> 2]", d.toString());
        assertEquals("[1 -> 2 (cycle)]", cs.toString());
        assertEquals("[1 <-> 2 (cycle)]", cd.toString());
    }

    private void testContract(LinkedList<Integer> list) {
        // empty
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        assertArrayEquals(new Object[]{}, list.toArray());
        assertEquals(-1, list.indexOf(1));
        assertFalse(list.contains(1));
        list.reverse();
        list.clear();
        assertThrows(NoSuchElementException.class, list::getFirst);
        assertThrows(NoSuchElementException.class, list::getLast);
        assertThrows(NoSuchElementException.class, list::removeFirst);
        assertThrows(NoSuchElementException.class, list::removeLast);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
        assertThrows(IndexOutOfBoundsException.class, () -> list.removeAt(0));
        assertThrows(IndexOutOfBoundsException.class, () -> list.addAt(1, 10));
        assertThrows(IndexOutOfBoundsException.class, () -> list.addAt(-1, 10));
        Iterator<Integer> emptyIt = list.iterator();
        assertFalse(emptyIt.hasNext());
        assertThrows(NoSuchElementException.class, emptyIt::next);

        // single
        list.addFirst(42);
        assertEquals(1, list.size());
        assertEquals(42, list.getFirst());
        assertEquals(42, list.getLast());
        assertEquals(42, list.get(0));
        list.reverse();
        assertArrayEquals(new Object[]{42}, list.toArray());
        assertEquals(42, list.removeFirst());
        assertTrue(list.isEmpty());
        list.addLast(99);
        assertEquals(99, list.removeLast());
        list.addAt(0, 7);
        assertEquals(7, list.removeAt(0));
        assertTrue(list.isEmpty());

        // add & get
        list.addLast(2); list.addFirst(1); list.addLast(5);
        list.addAt(2, 3); list.addAt(3, 4);
        assertArrayEquals(new Object[]{1, 2, 3, 4, 5}, list.toArray());
        for (int i = 0; i < 5; i++) assertEquals(i + 1, list.get(i));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(5));
        assertThrows(IndexOutOfBoundsException.class, () -> list.addAt(6, 9));

        // remove middle & bounds
        assertEquals(3, list.removeAt(2));
        assertArrayEquals(new Object[]{1, 2, 4, 5}, list.toArray());
        assertEquals(1, list.removeFirst());
        assertEquals(5, list.removeLast());
        assertArrayEquals(new Object[]{2, 4}, list.toArray());
        assertThrows(IndexOutOfBoundsException.class, () -> list.removeAt(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.removeAt(2));

        // null values & search
        list.clear();
        list.addLast(1); list.addLast(null); list.addLast(2); list.addLast(null);
        assertEquals(1, list.indexOf(null));
        assertTrue(list.contains(null));
        assertEquals(2, list.indexOf(2));
        assertEquals(-1, list.indexOf(99));
        assertFalse(list.contains(99));
        assertNull(list.removeAt(1));
        assertArrayEquals(new Object[]{1, 2, null}, list.toArray());
        assertNull(list.removeLast());
        assertFalse(list.contains(null));

        // reverse twice & reuse
        list.clear();
        for (int i = 1; i <= 4; i++) list.addLast(i);
        list.reverse();
        assertArrayEquals(new Object[]{4, 3, 2, 1}, list.toArray());
        assertEquals(4, list.getFirst());
        assertEquals(1, list.getLast());
        list.reverse();
        assertArrayEquals(new Object[]{1, 2, 3, 4}, list.toArray());
        list.clear();
        list.addLast(10); list.addFirst(5);
        assertArrayEquals(new Object[]{5, 10}, list.toArray());

        // iterator
        list.clear();
        list.addLast(1); list.addLast(2); list.addLast(3);
        Object[] seen = new Object[3];
        int i = 0;
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) seen[i++] = it.next();
        assertArrayEquals(new Object[]{1, 2, 3}, seen);
        assertThrows(NoSuchElementException.class, it::next);
    }
}
