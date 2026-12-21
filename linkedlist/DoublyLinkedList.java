package linkedlist;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class DoublyLinkedList<T> implements LinkedList<T> {
    private static class Node<T> {
        T value;
        Node<T> prev;
        Node<T> next;
        Node(T value, Node<T> prev, Node<T> next) {
            this.value = value;
            this.prev = prev;
            this.next = next;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    @Override
    public void addFirst(T value) {
        Node<T> node = new Node<>(value, null, head);
        if (head == null) {
            head = tail = node;
        } else {
            head.prev = node;
            head = node;
        }
        size++;
    }

    @Override
    public void addLast(T value) {
        Node<T> node = new Node<>(value, tail, null);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    @Override
    public void addAt(int index, T value) {
        checkAddIndex(index);
        if (index == 0) { addFirst(value); return; }
        if (index == size) { addLast(value); return; }
        Node<T> cur = nodeAt(index);
        Node<T> node = new Node<>(value, cur.prev, cur);
        cur.prev.next = node;
        cur.prev = node;
        size++;
    }

    @Override
    public T removeFirst() {
        ensureNotEmpty();
        T val = head.value;
        head = head.next;
        if (head == null) tail = null;
        else head.prev = null;
        size--;
        return val;
    }

    @Override
    public T removeLast() {
        ensureNotEmpty();
        T val = tail.value;
        tail = tail.prev;
        if (tail == null) head = null;
        else tail.next = null;
        size--;
        return val;
    }

    @Override
    public T removeAt(int index) {
        checkIndex(index);
        if (index == 0) return removeFirst();
        if (index == size - 1) return removeLast();
        Node<T> cur = nodeAt(index);
        cur.prev.next = cur.next;
        cur.next.prev = cur.prev;
        size--;
        return cur.value;
    }

    @Override
    public T get(int index) {
        checkIndex(index);
        return nodeAt(index).value;
    }

    @Override
    public T getFirst() {
        ensureNotEmpty();
        return head.value;
    }

    @Override
    public T getLast() {
        ensureNotEmpty();
        return tail.value;
    }

    @Override
    public int indexOf(T value) {
        int i = 0;
        for (Node<T> cur = head; cur != null; cur = cur.next, i++) {
            if (Objects.equals(cur.value, value)) return i;
        }
        return -1;
    }

    @Override
    public boolean contains(T value) { return indexOf(value) >= 0; }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public void clear() {
        head = tail = null;
        size = 0;
    }

    @Override
    public void reverse() {
        if (size <= 1) return;
        Node<T> cur = head;
        head = tail;
        tail = cur;
        while (cur != null) {
            Node<T> next = cur.next;
            cur.next = cur.prev;
            cur.prev = next;
            cur = next;
        }
    }

    public Object[] toArrayReverse() {
        Object[] result = new Object[size];
        int i = 0;
        for (Node<T> cur = tail; cur != null; cur = cur.prev) result[i++] = cur.value;
        return result;
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        int i = 0;
        for (Node<T> cur = head; cur != null; cur = cur.next) result[i++] = cur.value;
        return result;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node<T> cur = head;

            @Override
            public boolean hasNext() { return cur != null; }

            @Override
            public T next() {
                if (cur == null) throw new NoSuchElementException();
                T val = cur.value;
                cur = cur.next;
                return val;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (Node<T> cur = head; cur != null; cur = cur.next) {
            sb.append(cur.value);
            if (cur.next != null) sb.append(" <-> ");
        }
        return sb.append("]").toString();
    }

    private Node<T> nodeAt(int index) {
        if (index < size / 2) {
            Node<T> cur = head;
            for (int i = 0; i < index; i++) cur = cur.next;
            return cur;
        }
        Node<T> cur = tail;
        for (int i = size - 1; i > index; i--) cur = cur.prev;
        return cur;
    }

    private void ensureNotEmpty() {
        if (size == 0) throw new NoSuchElementException("List is empty");
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
    }

    private void checkAddIndex(int index) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
    }
}
