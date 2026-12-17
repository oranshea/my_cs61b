import edu.princeton.cs.algs4.In;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class WordFinder {
    /**
     *  Returns the maximum string according to the provider comparator.
     *  If multiple strings are considered equal by c, return the first in
     *  the array.
     *  Use loops. Don't use Collections.max or similar.
     */
    public static String findMax(String[] strings, Comparator<String> c) {
        String max = strings[0];
        for (int i = 0; i < strings.length; ++i) {
            if (c.compare(strings[i], max) > 0) {
                max = strings[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        In in = new In("data/mobydick.txt");
        String[] words = in.readAllStrings();

        //       Start by creating a Comparator that compares based on lower case vowels.
        Comparator<String> vowelComparator = WordComparators.getCharListComparator(List.of('a', 'e', 'i', 'o', 'u'));
        String max = findMax(words, vowelComparator);
        System.out.println(max);
        // Optional task: Play around with lists of words from Wikipedia articles.
         String[] zebraWords = ParseUtils.fetchWords("https://en.wikipedia.org/wiki/zebra");
         System.out.println(findMax(zebraWords, vowelComparator));
    }
}
