package stack;

import linkedlist.LinkedList;
import linkedlist.SinglyLinkedList;

import java.util.Iterator;
import java.util.Objects;

public class Stack<T> implements Iterable<T> {
    private final LinkedList<T> list;

    public Stack() {
        this(new SinglyLinkedList<>());
    }

    public Stack(LinkedList<T> backingList) {
        this.list = Objects.requireNonNull(backingList, "Backing list cannot be null");
    }

    public void push(T value) {
        list.addFirst(value);
    }

    public T pop() {
        return list.removeFirst();
    }

    public T peek() {
        return list.getFirst();
    }

    public boolean contains(T value) {
        return list.contains(value);
    }

    public int size() {
        return list.size();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public void clear() {
        list.clear();
    }

    public Object[] toArray() {
        return list.toArray();
    }

    @Override
    public Iterator<T> iterator() {
        return list.iterator();
    }

    @Override
    public String toString() {
        return list.toString();
    }
}
