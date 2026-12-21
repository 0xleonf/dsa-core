package linkedlist;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class CircularSinglyLinkedList<T> implements LinkedList<T> {
    private static class Node<T> {
        T value;
        Node<T> next;
        Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node<T> tail;
    private int size;

    @Override
    public void addFirst(T value) {
        if (tail == null) {
            tail = new Node<>(value, null);
            tail.next = tail;
        } else {
            tail.next = new Node<>(value, tail.next);
        }
        size++;
    }

    @Override
    public void addLast(T value) {
        addFirst(value);
        tail = tail.next;
    }

    @Override
    public void addAt(int index, T value) {
        checkAddIndex(index);
        if (index == 0) { addFirst(value); return; }
        if (index == size) { addLast(value); return; }
        Node<T> prev = nodeAt(index - 1);
        prev.next = new Node<>(value, prev.next);
        size++;
    }

    @Override
    public T removeFirst() {
        ensureNotEmpty();
        Node<T> head = tail.next;
        T val = head.value;
        if (size == 1) tail = null;
        else tail.next = head.next;
        size--;
        return val;
    }

    @Override
    public T removeLast() {
        ensureNotEmpty();
        if (size == 1) return removeFirst();
        Node<T> prev = nodeAt(size - 2);
        T val = tail.value;
        prev.next = tail.next;
        tail = prev;
        size--;
        return val;
    }

    @Override
    public T removeAt(int index) {
        checkIndex(index);
        if (index == 0) return removeFirst();
        if (index == size - 1) return removeLast();
        Node<T> prev = nodeAt(index - 1);
        T val = prev.next.value;
        prev.next = prev.next.next;
        size--;
        return val;
    }

    @Override
    public T get(int index) {
        checkIndex(index);
        return nodeAt(index).value;
    }

    @Override
    public T getFirst() {
        ensureNotEmpty();
        return tail.next.value;
    }

    @Override
    public T getLast() {
        ensureNotEmpty();
        return tail.value;
    }

    @Override
    public int indexOf(T value) {
        if (tail == null) return -1;
        Node<T> cur = tail.next;
        for (int i = 0; i < size; i++, cur = cur.next) {
            if (Objects.equals(cur.value, value)) return i;
        }
        return -1;
    }

    @Override
    public boolean contains(T value) { return indexOf(value) >= 0; }

    public void rotate() {
        if (tail != null) tail = tail.next;
    }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public void clear() {
        tail = null;
        size = 0;
    }

    @Override
    public void reverse() {
        if (size <= 1) return;
        Node<T> head = tail.next;
        Node<T> prev = tail;
        Node<T> cur = head;
        for (int i = 0; i < size; i++) {
            Node<T> next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        tail = head;
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        if (tail == null) return result;
        Node<T> cur = tail.next;
        for (int i = 0; i < size; i++, cur = cur.next) result[i] = cur.value;
        return result;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node<T> cur = tail == null ? null : tail.next;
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
        if (tail == null) return "[]";
        StringBuilder sb = new StringBuilder("[");
        Node<T> cur = tail.next;
        for (int i = 0; i < size; i++, cur = cur.next) {
            sb.append(cur.value);
            if (i < size - 1) sb.append(" -> ");
        }
        return sb.append(" (cycle)]").toString();
    }

    private Node<T> nodeAt(int index) {
        Node<T> cur = tail.next;
        for (int i = 0; i < index; i++) cur = cur.next;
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
