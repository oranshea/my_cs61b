import edu.princeton.cs.algs4.StdAudio;
import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdRandom;

/**
 * A five-key pentatonic keyboard played with the computer keyboard.
 * No graphics required — the StdDraw window just needs to exist (and have
 * focus!) so it can receive your key presses.
 */
public class PentatonicKeyboard {
    // The C major pentatonic scale: C4, D4, E4, G4, A4.
    // Suggested keys: a s d f g.

    static void main() {
        String keyboards = "asdfg";
        Double[] frequencies = {261.63, 293.66, 329.63, 392.00, 440.00};
        GuitarString[] strings = new GuitarString[keyboards.length()];

        for (int i = 0; i < 5; ++i) {
            strings[i] = new GuitarString(frequencies[i]);
        }

        // StdDraw needs a window to capture keystrokes. This is enough:
        StdDraw.setCanvasSize(400, 100);
        StdDraw.text(0.5, 0.5, "click here, then play: a s d f g");


        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                char key = StdDraw.nextKeyTyped();
                int index = keyboards.indexOf(key);
                if (index != -1) {
                    strings[index].pluck();
                }
            }

            double sum = 0.0;
            for (GuitarString string : strings) {
                sum += string.sample();
            }
            StdAudio.play(sum);
            for (GuitarString string : strings) {
                string.tic();
            }
        }
    }
}
