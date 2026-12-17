import java.util.Comparator;
import java.util.List;

public class WordComparators {
    private static class CharListComparator implements Comparator<String> {
        private final List<Character> chars;
        CharListComparator(List<Character> chars) {
            this.chars = chars;
        }

        private int countChar(String s, List<Character> chars) {
           int count = 0;
           for (int i = 0; i < s.length(); ++i) {
               if (chars.contains(s.charAt(i))) {
                    ++count;
               }
           }
           return count;
        }

        @Override
        public int compare(String o1, String o2) {
            return Integer.compare(countChar(o1, chars), countChar(o2, chars));
        }
    }

    /** Returns a comparator that orders strings by the number of lowercase 'x' characters (ascending). */
    public static Comparator<String> getXComparator() {
        return new CharListComparator(List.of('x'));
    }

    /** Returns a comparator that orders strings by the count of the given character (ascending). */
    public static Comparator<String> getCharComparator(char c) {
        return new CharListComparator(List.of(c));
    }

    /** Returns a comparator that orders strings by the total count of the given characters (ascending). */
    public static Comparator<String> getCharListComparator(List<Character> chars) {
        return new CharListComparator(chars);
    }
}
