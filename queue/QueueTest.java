package queue;

import linkedlist.CircularDoublyLinkedList;
import linkedlist.CircularSinglyLinkedList;
import linkedlist.DoublyLinkedList;
import linkedlist.SinglyLinkedList;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class QueueTest {

    @Test void testDefaultConstructor() { testContract(new Queue<>()); }
    @Test void testWithSinglyLinkedList() { testContract(new Queue<>(new SinglyLinkedList<>())); }
    @Test void testWithDoublyLinkedList() { testContract(new Queue<>(new DoublyLinkedList<>())); }
    @Test void testWithCircularSinglyLinkedList() { testContract(new Queue<>(new CircularSinglyLinkedList<>())); }
    @Test void testWithCircularDoublyLinkedList() { testContract(new Queue<>(new CircularDoublyLinkedList<>())); }

    @Test void testNullBackingListThrows() {
        assertThrows(NullPointerException.class, () -> new Queue<Integer>(null));
    }

    private void testContract(Queue<Integer> queue) {
        // empty
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
        assertArrayEquals(new Object[]{}, queue.toArray());
        assertFalse(queue.contains(1));
        assertThrows(NoSuchElementException.class, queue::dequeue);
        assertThrows(NoSuchElementException.class, queue::peek);
        Iterator<Integer> emptyIt = queue.iterator();
        assertFalse(emptyIt.hasNext());
        assertThrows(NoSuchElementException.class, emptyIt::next);

        // fifo order
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        assertFalse(queue.isEmpty());
        assertEquals(3, queue.size());
        assertEquals(10, queue.peek());
        assertArrayEquals(new Object[]{10, 20, 30}, queue.toArray());
        assertTrue(queue.contains(20));
        assertFalse(queue.contains(99));

        assertEquals(10, queue.dequeue());
        assertEquals(20, queue.peek());
        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());
        assertTrue(queue.isEmpty());
        assertThrows(NoSuchElementException.class, queue::dequeue);

        // null values & clear
        queue.enqueue(1);
        queue.enqueue(null);
        queue.enqueue(2);
        assertTrue(queue.contains(null));
        assertEquals(1, queue.dequeue());
        assertNull(queue.peek());
        assertNull(queue.dequeue());
        assertEquals(1, queue.size());

        queue.clear();
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
        assertThrows(NoSuchElementException.class, queue::peek);

        // iterator (front to back)
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        Object[] seen = new Object[3];
        int i = 0;
        Iterator<Integer> it = queue.iterator();
        while (it.hasNext()) seen[i++] = it.next();
        assertArrayEquals(new Object[]{1, 2, 3}, seen);
        assertThrows(NoSuchElementException.class, it::next);
    }
}
