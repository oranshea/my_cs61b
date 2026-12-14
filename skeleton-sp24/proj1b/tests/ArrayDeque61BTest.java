import jh61b.utils.Reflection;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.sql.Array;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Random;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;

public class ArrayDeque61BTest {

    @Test
    @DisplayName("ArrayDeque61B has no fields besides backing array and primitives")
    void noNonTrivialFields() {
        List<Field> badFields = Reflection.getFields(ArrayDeque61B.class).filter(f -> !(f.getType().isPrimitive() || f.getType().equals(Object[].class) || f.isSynthetic())).toList();

        assertWithMessage("Found fields that are not array or primitives").that(badFields).isEmpty();
    }

    @Test
    public void addLastTestBasic() {
        Deque61B<String> ad = new ArrayDeque61B<>();

        ad.addLast("front"); // after this call we expect: ["front"]
        ad.addLast("middle"); // after this call we expect: ["front", "middle"]
        ad.addLast("back"); // after this call we expect: ["front", "middle", "back"]
        assertThat(ad.toList()).containsExactly("front", "middle", "back").inOrder();
    }

    @Test
    public void addFirstTestBasic() {
        Deque61B<String> ad = new ArrayDeque61B<>();

        ad.addFirst("back");
        ad.addFirst("middle");
        ad.addFirst("front");
        assertThat(ad.toList()).containsExactly("front", "middle", "back").inOrder();
    }

    @Test
    public void addMixedTest() {
        Deque61B<Integer> deque = new ArrayDeque61B<>();

        deque.addFirst(2);
        deque.addLast(3);
        deque.addFirst(1);
        deque.addLast(4);

        assertThat(deque.toList()).containsExactly(1, 2, 3, 4).inOrder();
    }

    @Test
    public void addFirstWraparoundTest() {
        Deque61B<Integer> deque = new ArrayDeque61B<>();

        for (int i = 0; i < 6; i++) {
            deque.addFirst(i);
        }

        assertThat(deque.toList()).containsExactly(5, 4, 3, 2, 1, 0).inOrder();
    }

    @Test
    public void addLastWraparoundTest() {
        Deque61B<Integer> deque = new ArrayDeque61B<>();

        for (int i = 0; i < 6; i++) {
            deque.addLast(i);
        }

        assertThat(deque.toList()).containsExactly(0, 1, 2, 3, 4, 5).inOrder();
    }

    @Test
    public void addFullCapacityTest() {
        Deque61B<Integer> deque = new ArrayDeque61B<>();

        for (int i = 0; i < 8; i++) {
            deque.addLast(i);
        }

        assertThat(deque.size()).isEqualTo(8);
        assertThat(deque.toList()).containsExactly(0, 1, 2, 3, 4, 5, 6, 7).inOrder();
    }

    @Test
    public void addLastResizeTest() {
        Deque61B<Integer> deque = new ArrayDeque61B<>();

        for (int i = 0; i < 9; i++) {
            deque.addLast(i);
        }

        assertThat(deque.size()).isEqualTo(9);
        assertThat(deque.toList()).containsExactly(0, 1, 2, 3, 4, 5, 6, 7, 8).inOrder();

    }

    @Test
    public void addFirstResizeTest() {
        Deque61B<Integer> deque = new ArrayDeque61B<>();

        for (int i = 0; i < 9; i++) {
            deque.addFirst(i);
        }

        assertThat(deque.size()).isEqualTo(9);
        assertThat(deque.toList()).containsExactly(8, 7, 6, 5, 4, 3, 2, 1, 0).inOrder();
    }

    @Test
    public void multipleResizeTest() {
        Deque61B<Integer> deque = new ArrayDeque61B<>();
        List<Integer> expected = new ArrayList<>();

        for (int i = 0; i < 1000; i++) {
            deque.addLast(i);
            expected.add(i);
        }

        assertThat(deque.size()).isEqualTo(1000);
        assertThat(deque.toList())
                .containsExactlyElementsIn(expected).inOrder();
    }

    @Test
    public void getTest() {
        Deque61B<Integer> deque = new ArrayDeque61B<>();
        deque.addFirst(2);
        deque.addLast(3);
        deque.addFirst(1);
        deque.addLast(4);

        assertThat(deque.get(0)).isEqualTo(1);
        assertThat(deque.get(4)).isEqualTo(null);
        assertThat(deque.get(-1)).isEqualTo(null);
    }

    @Test
    public void isEmptyTest() {
        Deque61B<Integer> deque = new ArrayDeque61B<>();
        assertThat(deque.isEmpty()).isTrue();
        deque.addFirst(2);
        assertThat(deque.isEmpty()).isFalse();
    }

    @Test
    public void removeLastTest() {
        Deque61B<Integer> deque = new ArrayDeque61B<>();
        List<Integer> expected = new ArrayList<>();
        for (int i = 0; i < 50; ++i) {
            deque.addLast(i);
            expected.add(i);
        }
        assertThat(deque.removeLast()).isEqualTo(expected.removeLast());
        assertThat(deque.toList()).containsExactlyElementsIn(expected).inOrder();
        for (int i = 0; i < 30; ++i)  {
            deque.removeLast();
            expected.removeLast();
        }
        assertThat(deque.toList()).containsExactlyElementsIn(expected).inOrder();
    }
    @Test
    public void removeFirstTest() {
        Deque61B<Integer> deque = new ArrayDeque61B<>();
        List<Integer> expected = new ArrayList<>();
        for (int i = 0; i < 50; ++i) {
            deque.addLast(i);
            expected.add(i);
        }
        deque.removeFirst();
        expected.removeFirst();
        assertThat(deque.toList()).containsExactlyElementsIn(expected).inOrder();
        for (int i = 0; i < 30; ++i)  {
            deque.removeFirst();
            expected.removeFirst();
        }
        assertThat(deque.toList()).containsExactlyElementsIn(expected).inOrder();
    }

    @Test
    public void randomizedTest() {
        Random random = new Random(42);

        Deque61B<Integer> actual = new ArrayDeque61B<>();
        List<Integer> expected = new ArrayList<>();

        for (int i = 0; i < 1000; i++) {
            int operation = random.nextInt(4);
            int value = random.nextInt(100);

            switch (operation) {
                case 0:
                    // addFirst(value)
                    actual.addFirst(value);
                    expected.addFirst(value);
                    break;
                case 1:
                    // addLast(value)
                    actual.addLast(value);
                    expected.addLast(value);
                    break;
                case 2:
                    // removeFirst()
                    if (expected.isEmpty()) {
                        assertThat(actual.removeFirst()).isNull();
                    } else {
                        assertThat(actual.removeFirst())
                                .isEqualTo(expected.removeFirst());
                    }
                    break;
                case 3:
                    // removeLast()
                    if (expected.isEmpty()) {
                        assertThat(actual.removeLast()).isNull();
                    } else {
                        assertThat(actual.removeLast())
                                .isEqualTo(expected.removeLast());
                    }
                    break;
                default:
                    throw new AssertionError();
            }
            assertThat(actual.toList()).isEqualTo(expected);
            assertThat(actual.size()).isEqualTo(expected.size());
        }
    }
}
