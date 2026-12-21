package linkedlist;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class CircularDoublyLinkedList<T> implements LinkedList<T> {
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
    private int size;

    @Override
    public void addFirst(T value) {
        addLast(value);
        head = head.prev;
    }

    @Override
    public void addLast(T value) {
        if (head == null) {
            head = new Node<>(value, null, null);
            head.next = head;
            head.prev = head;
        } else {
            Node<T> tail = head.prev;
            Node<T> node = new Node<>(value, tail, head);
            tail.next = node;
            head.prev = node;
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
        if (size == 1) {
            head = null;
        } else {
            Node<T> tail = head.prev;
            head = head.next;
            head.prev = tail;
            tail.next = head;
        }
        size--;
        return val;
    }

    @Override
    public T removeLast() {
        ensureNotEmpty();
        if (size == 1) return removeFirst();
        Node<T> tail = head.prev;
        T val = tail.value;
        tail.prev.next = head;
        head.prev = tail.prev;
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
        return head.prev.value;
    }

    @Override
    public int indexOf(T value) {
        if (head == null) return -1;
        Node<T> cur = head;
        for (int i = 0; i < size; i++, cur = cur.next) {
            if (Objects.equals(cur.value, value)) return i;
        }
        return -1;
    }

    @Override
    public boolean contains(T value) { return indexOf(value) >= 0; }

    public void rotateForward() {
        if (head != null) head = head.next;
    }

    public void rotateBackward() {
        if (head != null) head = head.prev;
    }

    public Object[] toArrayReverse() {
        Object[] result = new Object[size];
        if (head == null) return result;
        Node<T> cur = head.prev;
        for (int i = 0; i < size; i++, cur = cur.prev) result[i] = cur.value;
        return result;
    }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public void clear() {
        head = null;
        size = 0;
    }

    @Override
    public void reverse() {
        if (size <= 1) return;
        Node<T> cur = head;
        for (int i = 0; i < size; i++) {
            Node<T> next = cur.next;
            cur.next = cur.prev;
            cur.prev = next;
            cur = next;
        }
        head = head.next;
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        if (head == null) return result;
        Node<T> cur = head;
        for (int i = 0; i < size; i++, cur = cur.next) result[i] = cur.value;
        return result;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node<T> cur = head;
            private int remaining = size;

            @Override
            public boolean hasNext() { return remaining > 0; }

            @Override
            public T next() {
                if (remaining == 0) throw new NoSuchElementException();
                T val = cur.value;
                cur = cur.next;
                remaining--;
                return val;
            }
        };
    }

    @Override
    public String toString() {
        if (head == null) return "[]";
        StringBuilder sb = new StringBuilder("[");
        Node<T> cur = head;
        for (int i = 0; i < size; i++, cur = cur.next) {
            sb.append(cur.value);
            if (i < size - 1) sb.append(" <-> ");
        }
        return sb.append(" (cycle)]").toString();
    }

    private Node<T> nodeAt(int index) {
        if (index < size / 2) {
            Node<T> cur = head;
            for (int i = 0; i < index; i++) cur = cur.next;
            return cur;
        }
        Node<T> cur = head.prev;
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
