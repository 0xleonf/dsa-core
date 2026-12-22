package queue;

import linkedlist.LinkedList;
import linkedlist.SinglyLinkedList;

import java.util.Iterator;
import java.util.Objects;

public class Queue<T> implements Iterable<T> {
    private final LinkedList<T> list;

    public Queue() {
        this(new SinglyLinkedList<>());
    }

    public Queue(LinkedList<T> backingList) {
        this.list = Objects.requireNonNull(backingList, "Backing list cannot be null");
    }

    public void enqueue(T value) {
        list.addLast(value);
    }

    public T dequeue() {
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
