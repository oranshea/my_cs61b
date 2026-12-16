import edu.princeton.cs.algs4.StdDraw;

/**
 * A 16x16 tone matrix, built from scratch on top of StdDraw and your
 * GuitarString. See the spec for the full description. The design is up to
 * you — the snippets below are the only StdDraw magic you need.
 */
public class ToneMatrix {
  public static final int ROWS = 16;
  public static final int COLS = 16;
  private static final int SIZE = 16;

  private boolean[][] grid = new boolean[SIZE][SIZE];
  private GuitarString[] strings = new GuitarString[SIZE];
  private int currentColumn;
  private int sampleCount;
  private int previousPressedRow;
  private int previousPressedCol;
  boolean wasMousePressed;
  private boolean paintValue;

  public ToneMatrix() {
    int[] sequency = {0, 2, 4, 7, 9, 12, 14, 16, 19, 21, 24, 26, 28, 31, 33, 36};
    for (int i = 0; i < SIZE; ++i) {
      double frequency = 130.81 * Math.pow(2.0, (double) sequency[i] / 12);
      strings[i] = new GuitarString(frequency);
    }
    currentColumn = 0;
    sampleCount = 44100;
    wasMousePressed = false;
    previousPressedRow = -1;
    previousPressedCol = -1;
  }

  private void drawGrid() {
    StdDraw.clear();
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

  static void main() {
    StdDraw.setXscale(0, COLS);
    StdDraw.setYscale(0, ROWS);
    StdDraw.enableDoubleBuffering();

    ToneMatrix matrix = new ToneMatrix();
    matrix.drawGrid();

    while (true) {
      if (matrix.handleMouseInput()) {
        matrix.drawGrid();
      }
    }
  }
}
