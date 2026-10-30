import org.junit.jupiter.api.Test;

import java.util.LinkedList;
import java.util.Random;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;

/** Performs some basic linked list tests. */
public class LinkedListDeque61BTest {

     @Test
     /** In this test, we have three different assert statements that verify that addFirst works correctly. */
     public void addFirstTestBasic() {
         Deque61B<String> lld1 = new LinkedListDeque61B<>();

         lld1.addFirst("back"); // after this call we expect: ["back"]
         assertThat(lld1.toList()).containsExactly("back").inOrder();

         lld1.addFirst("middle"); // after this call we expect: ["middle", "back"]
         assertThat(lld1.toList()).containsExactly("middle", "back").inOrder();

         lld1.addFirst("front"); // after this call we expect: ["front", "middle", "back"]
         assertThat(lld1.toList()).containsExactly("front", "middle", "back").inOrder();

         /* Note: The first two assertThat statements aren't really necessary. For example, it's hard
            to imagine a bug in your code that would lead to ["front"] and ["front", "middle"] failing,
            but not ["front", "middle", "back"].
          */
     }

     @Test
     /** In this test, we use only one assertThat statement. IMO this test is just as good as addFirstTestBasic.
      *  In other words, the tedious work of adding the extra assertThat statements isn't worth it. */
     public void addLastTestBasic() {
         Deque61B<String> lld1 = new LinkedListDeque61B<>();

         lld1.addLast("front"); // after this call we expect: ["front"]
         lld1.addLast("middle"); // after this call we expect: ["front", "middle"]
         lld1.addLast("back"); // after this call we expect: ["front", "middle", "back"]
         assertThat(lld1.toList()).containsExactly("front", "middle", "back").inOrder();
     }

     @Test
     /** This test performs interspersed addFirst and addLast calls. */
     public void addFirstAndAddLastTest() {
         Deque61B<Integer> lld1 = new LinkedListDeque61B<>();

         /* I've decided to add in comments the state after each call for the convenience of the
            person reading this test. Some programmers might consider this excessively verbose. */
         lld1.addLast(0);   // [0]
         lld1.addLast(1);   // [0, 1]
         lld1.addFirst(-1); // [-1, 0, 1]
         lld1.addLast(2);   // [-1, 0, 1, 2]
         lld1.addFirst(-2); // [-2, -1, 0, 1, 2]

         assertThat(lld1.toList()).containsExactly(-2, -1, 0, 1, 2).inOrder();
     }

    // Below, you'll write your own tests for LinkedListDeque61B.
    @Test
    public void isEmptyTestBasic() {
        Deque61B<String> lld1 = new LinkedListDeque61B<>();
        assertThat(lld1.isEmpty()).isTrue();
        lld1.addLast("back");
        assertThat(lld1.isEmpty()).isFalse();
    }

    @Test
    public void sizeTestBasic() {
        Deque61B<String> lld1 = new LinkedListDeque61B<>();
        assertThat(lld1.size()).isEqualTo(0);
        lld1.addLast("back");
        assertThat(lld1.size()).isEqualTo(1);
        lld1.addFirst("front");
        assertThat(lld1.size()).isEqualTo(2);
    }

    @Test
    public void getTestBasic() {
        Deque61B<String> lld1 = new LinkedListDeque61B<>();
        assertThat(lld1.get(0)).isEqualTo(null);
        assertThat(lld1.get(67)).isEqualTo(null);
        assertThat(lld1.get(-91)).isEqualTo(null);
        lld1.addLast("back");
        assertThat(lld1.get(0)).isEqualTo("back");
        lld1.addFirst("front");
        assertThat(lld1.get(0)).isEqualTo("front");
        assertThat(lld1.get(1)).isEqualTo("back");
    }

    @Test
    public void getRecursiveTestBasic() {
        Deque61B<String> lld1 = new LinkedListDeque61B<>();
        assertThat(lld1.getRecursive(0)).isEqualTo(null);
        assertThat(lld1.getRecursive(67)).isEqualTo(null);
        assertThat(lld1.getRecursive(-91)).isEqualTo(null);
        lld1.addLast("back");
        assertThat(lld1.getRecursive(0)).isEqualTo("back");
        lld1.addFirst("front");
        assertThat(lld1.getRecursive(0)).isEqualTo("front");
        assertThat(lld1.getRecursive(1)).isEqualTo("back");
    }

    @Test
    public void removeFirstAndRemoveLastTest() {
        Deque61B<Integer> lld1 = new LinkedListDeque61B<>();
        lld1.addLast(0);   // [0]
        lld1.addLast(1);   // [0, 1]
        lld1.addFirst(-1); // [-1, 0, 1]
        lld1.addLast(2);   // [-1, 0, 1, 2]
        lld1.addFirst(-2); // [-2, -1, 0, 1, 2]

        assertThat(lld1.toList()).containsExactly(-2, -1, 0, 1, 2).inOrder();
        assertThat(lld1.size()).isEqualTo(5);
        assertThat(lld1.removeFirst()).isEqualTo(-2);
        assertThat(lld1.toList()).containsExactly(-1, 0, 1, 2).inOrder();
        assertThat(lld1.removeFirst()).isEqualTo(-1);
        assertThat(lld1.toList()).containsExactly(0, 1, 2).inOrder();
        assertThat(lld1.removeLast()).isEqualTo(2);
        assertThat(lld1.toList()).containsExactly(0, 1).inOrder();
        assertThat(lld1.removeLast()).isEqualTo(1);
        assertThat(lld1.toList()).containsExactly(0).inOrder();
        assertThat(lld1.removeFirst()).isEqualTo(0);
        assertThat(lld1.size()).isEqualTo(0);
        assertThat(lld1.isEmpty()).isTrue();
        assertThat(lld1.removeLast()).isEqualTo(null);
        assertThat(lld1.removeFirst()).isEqualTo(null);
    }
    @Test
    public void randomizedTest() {
        Random random = new Random(42);

        Deque61B<Integer> actual = new LinkedListDeque61B<>();
        LinkedList<Integer> expected = new LinkedList<>();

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