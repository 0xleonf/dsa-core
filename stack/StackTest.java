package stack;

import linkedlist.CircularDoublyLinkedList;
import linkedlist.CircularSinglyLinkedList;
import linkedlist.DoublyLinkedList;
import linkedlist.SinglyLinkedList;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    @Test void testDefaultConstructor() { testContract(new Stack<>()); }
    @Test void testWithSinglyLinkedList() { testContract(new Stack<>(new SinglyLinkedList<>())); }
    @Test void testWithDoublyLinkedList() { testContract(new Stack<>(new DoublyLinkedList<>())); }
    @Test void testWithCircularSinglyLinkedList() { testContract(new Stack<>(new CircularSinglyLinkedList<>())); }
    @Test void testWithCircularDoublyLinkedList() { testContract(new Stack<>(new CircularDoublyLinkedList<>())); }

    @Test void testNullBackingListThrows() {
        assertThrows(NullPointerException.class, () -> new Stack<Integer>(null));
    }

    private void testContract(Stack<Integer> stack) {
        // empty
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
        assertArrayEquals(new Object[]{}, stack.toArray());
        assertFalse(stack.contains(1));
        assertThrows(NoSuchElementException.class, stack::pop);
        assertThrows(NoSuchElementException.class, stack::peek);
        Iterator<Integer> emptyIt = stack.iterator();
        assertFalse(emptyIt.hasNext());
        assertThrows(NoSuchElementException.class, emptyIt::next);

        // lifo order
        stack.push(10);
        stack.push(20);
        stack.push(30);
        assertFalse(stack.isEmpty());
        assertEquals(3, stack.size());
        assertEquals(30, stack.peek());
        assertArrayEquals(new Object[]{30, 20, 10}, stack.toArray());
        assertTrue(stack.contains(20));
        assertFalse(stack.contains(99));

        assertEquals(30, stack.pop());
        assertEquals(20, stack.peek());
        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
        assertTrue(stack.isEmpty());
        assertThrows(NoSuchElementException.class, stack::pop);

        // null values & clear
        stack.push(1);
        stack.push(null);
        stack.push(2);
        assertTrue(stack.contains(null));
        assertEquals(2, stack.pop());
        assertNull(stack.peek());
        assertNull(stack.pop());
        assertEquals(1, stack.size());

        stack.clear();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
        assertThrows(NoSuchElementException.class, stack::peek);

        // iterator (top to bottom)
        stack.push(1);
        stack.push(2);
        stack.push(3);
        Object[] seen = new Object[3];
        int i = 0;
        Iterator<Integer> it = stack.iterator();
        while (it.hasNext()) seen[i++] = it.next();
        assertArrayEquals(new Object[]{3, 2, 1}, seen);
        assertThrows(NoSuchElementException.class, it::next);
    }
}
