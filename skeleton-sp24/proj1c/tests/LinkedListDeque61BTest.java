import deque.Deque61B;
import deque.LinkedListDeque61B;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;

public class LinkedListDeque61BTest {
    @Test
    public void iterableTest() {
        Deque61B<Integer> deque = new LinkedListDeque61B<>();
        List<Integer> expected = new ArrayList<>();

        for (int i = 0; i < 100; ++i) {
            deque.addLast(i);
            expected.add(i);
        }

        assertThat(deque)
                .containsExactlyElementsIn(expected)
                .inOrder();
    }

    @Test
    public void testEqualDeques61B() {
        Deque61B<String> lld1 = new LinkedListDeque61B<>();
        Deque61B<String> lld2 = new LinkedListDeque61B<>();

        lld1.addLast("front");
        lld1.addLast("middle");
        lld1.addLast("back");

        lld2.addLast("front");
        lld2.addLast("middle");
        lld2.addLast("back");

        assertThat(lld1).isEqualTo(lld2);
    }

    @Test
    public void toStringTest() {
        Deque61B<Integer> deque = new LinkedListDeque61B<>();
        deque.addLast(1);
        deque.addLast(2);
        deque.addLast(3);
        assertThat(deque.toString()).isEqualTo("[1, 2, 3]");
    }
}
