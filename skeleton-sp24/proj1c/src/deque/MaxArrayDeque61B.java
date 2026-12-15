package deque;

import java.util.Comparator;


public class MaxArrayDeque61B<T> extends ArrayDeque61B<T> {

    private final Comparator<T> comparator;

    public MaxArrayDeque61B(Comparator<T> c) {
        super();
        comparator = c;
    }

    public T max() {
        return max(comparator);
    }

    public T max(Comparator<T> c) {
        if (isEmpty()) {
            return null;
        }
        T max = get(0);
        for (T x : this) {
            if(c.compare(x, max) > 0) {
                max = x;
            }
        }
        return max;
    }
}

