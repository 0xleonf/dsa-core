package linkedlist;

public interface LinkedList<T> extends Iterable<T> {
    void addFirst(T value);
    void addLast(T value);
    void addAt(int index, T value);

    T removeFirst();
    T removeLast();
    T removeAt(int index);

    T get(int index);
    T getFirst();
    T getLast();
    int indexOf(T value);
    boolean contains(T value);

    int size();
    boolean isEmpty();
    void clear();
    void reverse();
    Object[] toArray();
}
