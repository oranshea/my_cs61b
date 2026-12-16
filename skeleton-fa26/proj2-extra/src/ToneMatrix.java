import edu.princeton.cs.algs4.StdAudio;
import edu.princeton.cs.algs4.StdDraw;

/**
 * A 16x16 tone matrix, built from scratch on top of StdDraw and your
 * GuitarString. See the spec for the full description. The design is up to
 * you — the snippets below are the only StdDraw magic you need.
 */
public class ToneMatrix {
  public static final int ROWS = 16;
  public static final int COLS = 16;
  private static final int SAMPLES_PER_COLUMN = 6000;
  private static final int CELL_SIZE = 32;

  private final boolean[][] grid = new boolean[ROWS][COLS];
  private final GuitarString[] strings = new GuitarString[ROWS];
  private int currentColumn;
  private int sampleCount;
  private int previousPressedRow;
  private int previousPressedCol;
  private boolean wasMousePressed;
  private boolean paintValue;
  private boolean muted = false;
  private boolean paused = false;


  public ToneMatrix() {
    int[] sequency = {0, 2, 4, 7, 9, 12, 14, 16, 19, 21, 24, 26, 28, 31, 33, 36};
    for (int i = 0; i < ROWS; ++i) {
      double frequency = 130.81 * Math.pow(2.0, (double) sequency[i] / 12);
      strings[i] = new GuitarString(frequency);
    }
    currentColumn = 0;
    sampleCount = 0;
    wasMousePressed = false;
    previousPressedRow = -1;
    previousPressedCol = -1;
  }

  private void drawGrid() {
    for (int r = 0; r < ROWS; r++) {
      for (int c = 0; c < COLS; c++) {
        if (grid[r][c]) {
          if (c == currentColumn) {
            StdDraw.setPenColor(StdDraw.CYAN);
          } else {
            StdDraw.setPenColor(StdDraw.GRAY);
          }
        } else {
          if (c == currentColumn) {
            StdDraw.setPenColor(StdDraw.WHITE);
          } else {
            StdDraw.setPenColor(StdDraw.DARK_GRAY);
          }
        }
        StdDraw.filledRectangle(c + 0.5, r + 0.5, 0.45, 0.45);
      }
    }
    StdDraw.show();
  }

  private boolean handleMouseInput() {
    boolean pressed = StdDraw.isMousePressed();
    boolean changed = false;

    if (pressed) {
      int c = (int) Math.floor(StdDraw.mouseX());
      int r = (int) Math.floor(StdDraw.mouseY());
      if (r >= 0 && r < ROWS && c >= 0 && c < COLS) {
        if (!wasMousePressed) {
          paintValue = !grid[r][c];
        }
        if (!wasMousePressed || r != previousPressedRow || c != previousPressedCol) {
          changed = grid[r][c] != paintValue;
          grid[r][c] = paintValue;
        }
        previousPressedRow = r;
        previousPressedCol = c;
      }
    }
    wasMousePressed = pressed;
    return changed;
  }

  private void playSample() {
    double sum = 0.0;
    for (GuitarString string : strings) {
      sum += string.sample();
    }
    StdAudio.play(muted ? 0.0 : sum);
    for (GuitarString string : strings) {
      string.tic();
    }

  }

  private void playString() {
    for (int row = 0; row < ROWS; ++row) {
      if (grid[row][currentColumn]) {
        strings[row].pluck();
      }
    }
  }

  private boolean moveColumn() {
    if (paused) {
      return false;
    }
    sampleCount += 1;
    if (sampleCount < SAMPLES_PER_COLUMN) {
      return false;
    } else {
      sampleCount = 0;
      currentColumn = (currentColumn + 1) % COLS;
      playString();
      return true;
    }
  }

  private void clearGrid() {
    for (int r = 0; r < ROWS; ++r) {
      for (int c = 0; c < COLS; ++c) {
        grid[r][c] = false;
      }
    }
  }

  private boolean handleKeyboardInput() {
    if (StdDraw.hasNextKeyTyped()) {
      char key = StdDraw.nextKeyTyped();
      if (key == 'm' || key == 'M') {
        muted = !muted;
      } else if (key == '1') {
        changeInstrument(Instrument.GUITAR);
      } else if (key == '2') {
        changeInstrument(Instrument.HARP);
      } else if (key == '3') {
        changeInstrument(Instrument.DRUM);
      } else if (key == ' ') {
        paused = !paused;
        if (!paused) {
          sampleCount = 0;
          playString();
        }
      } else if (key == 'c' || key == 'C') {
        clearGrid();
      }
      return true;
    }
    return false;
  }

  private void changeInstrument(Instrument instrument) {
    for (GuitarString string : strings) {
      string.setInstrument(instrument);
    }
  }

  static void main() {
    StdDraw.setCanvasSize(COLS * CELL_SIZE, ROWS * CELL_SIZE);
    StdDraw.setXscale(0, COLS);
    StdDraw.setYscale(0, ROWS);
    StdDraw.enableDoubleBuffering();

    ToneMatrix matrix = new ToneMatrix();
    matrix.drawGrid();

    while (true) {
      boolean keyboardPressed = matrix.handleKeyboardInput();
      boolean mouseChanged = matrix.handleMouseInput();
      matrix.playSample();
      boolean columnChanged = matrix.moveColumn();
      if (mouseChanged || columnChanged || keyboardPressed) {
        matrix.drawGrid();
      }
    }
  }
}
