import java.util.ArrayList;
import java.util.List;

public class LinkedListDeque61B<T> implements Deque61B<T> {

    private final Node sentinel;
    private int size = 0;

    private class Node {
        private T value;
        private Node prev;
        private Node next;
    }

    public LinkedListDeque61B() {
        sentinel = new Node();
        sentinel.value = null;
        sentinel.prev = sentinel;
        sentinel.next = sentinel;
    }

    @Override
    public void addFirst(T x) {
        Node newNode = new Node();
        newNode.value = x;
        newNode.prev = sentinel;
        newNode.next = sentinel.next;
        sentinel.next.prev = newNode;
        sentinel.next = newNode;
        ++size;
    }

    @Override
    public void addLast(T x) {
        Node newNode = new Node();
        newNode.value = x;
        newNode.next = sentinel;
        newNode.prev = sentinel.prev;
        sentinel.prev.next = newNode;
        sentinel.prev = newNode;
        ++size;
    }

    @Override
    public List<T> toList() {
        List<T> list = new ArrayList<>();
        Node current = sentinel.next;
        while (current != sentinel) {
            list.add(current.value);
            current = current.next;
        }
        return list;
    }

    @Override
    public boolean isEmpty() {
        return sentinel.next == sentinel;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public T removeFirst() {
        if (this.isEmpty()) {
            return null;
        }
        T removedValue = sentinel.next.value;
        sentinel.next = sentinel.next.next;
        sentinel.next.prev = sentinel;
        --size;
        return removedValue;
    }

    @Override
    public T removeLast() {
        if (this.isEmpty()) {
            return null;
        }
        T removedValue = sentinel.prev.value;
        sentinel.prev = sentinel.prev.prev;
        sentinel.prev.next = sentinel;
        --size;
        return removedValue;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        int n = 0;
        Node current = sentinel.next;
        while (n != index) {
            current = current.next;
            ++n;
        }
        return current.value;
    }

    @Override
    public T getRecursive(int index) {
        Node getNode = getRecursiveHelper(index);
        if (getNode == null) {
            return null;
        }
        return getNode.value;
    }

    private Node getRecursiveHelper(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        if (index == 0) {
            return sentinel.next;
        }
        return getRecursiveHelper(index - 1).next;
    }
}
