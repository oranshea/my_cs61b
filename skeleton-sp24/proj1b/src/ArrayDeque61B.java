import java.util.ArrayList;
import java.util.List;

public class ArrayDeque61B<T> implements Deque61B<T> {
    private T[] array;
    private int firstIndex;
    private int lastIndex;
    private int size;
    private int capacity;
    private static final int MIN_CAPACITY = 8;

    public ArrayDeque61B() {
        array = (T[]) new Object[MIN_CAPACITY];
        capacity = MIN_CAPACITY;
        size = 0;
        firstIndex = 2;
        lastIndex = 2;
    }

    private void resize(int newCapacity) {
        T[] newArray = (T[]) new Object[newCapacity];
        for (int i = 0; i < size; ++i) {
            newArray[i] = get(i);
        }
        array = newArray;
        firstIndex = 0;
        lastIndex = size;
        capacity = newCapacity;
    }

    @Override
    public void addFirst(T x) {
        if (size == capacity) {
            resize(capacity * 2);
        }
        firstIndex = Math.floorMod(firstIndex - 1, capacity);
        array[firstIndex] = x;
        size += 1;
    }

    @Override
    public void addLast(T x) {
        if (size == capacity) {
            resize(capacity * 2);
        }
        array[lastIndex] = x;
        lastIndex = Math.floorMod(lastIndex + 1, capacity);
        size += 1;

    }

    @Override
    public List<T> toList() {
        List<T> list = new ArrayList<>(capacity);
        for (int i = 0; i < size; ++i) {
            list.add(get(i));
        }
        return list;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public T removeFirst() {
        if (size <= 0) {
            return null;
        }
        T ret = array[firstIndex];
        array[firstIndex] = null;
        firstIndex = Math.floorMod(firstIndex + 1, capacity);
        size -= 1;
        if (size >= MIN_CAPACITY && size < capacity * 0.25) {
            resize(capacity / 2);
        }
        return ret;
    }

    @Override
    public T removeLast() {
        if (size <= 0) {
            return null;
        }
        lastIndex = Math.floorMod(lastIndex - 1, capacity);
        T ret = array[lastIndex];
        array[lastIndex] = null;
        size -= 1;
        if (size >= MIN_CAPACITY && size < capacity * 0.25) {
            resize(capacity / 2);
        }
        return ret;
    }

    @Override
    public T get(int index) {
        if (index >= 0 && index < size) {
            return array[Math.floorMod(firstIndex + index, capacity)];
        } else {
            return null;
        }
    }

    @Override
    public T getRecursive(int index) {
        throw new UnsupportedOperationException("No need to implement getRecursive for proj 1b");
    }
}
