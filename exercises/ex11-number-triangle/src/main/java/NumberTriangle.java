import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class NumberTriangle {

  private final int root;

  private NumberTriangle left;
  private NumberTriangle right;

  public NumberTriangle(int root) {
    this.root = root;
  }

  public void setLeft(NumberTriangle left) {
    this.left = left;
  }

  public void setRight(NumberTriangle right) {
    this.right = right;
  }

  public int getRoot() {
    return root;
  }

  public boolean isLeaf() {
    return right == null && left == null;
  }

  public int retrieve(String path) {
    NumberTriangle current = this;
    for (int i = 0; i < path.length(); i++) {
      char c = path.charAt(i);
      if (c == 'l') {
        current = current.left;
      } else if (c == 'r') {
        current = current.right;
      }
    }
    return current.getRoot();
  }

  public static NumberTriangle loadTriangle(String fname) throws IOException {
    BufferedReader br = Files.newBufferedReader(Path.of(fname));

    NumberTriangle top = null;
    NumberTriangle[] prevRow = null;

    String line = br.readLine();
    while (line != null) {
      String trimmed = line.trim();
      if (!trimmed.isEmpty()) {
        String[] tokens = trimmed.split("\\s+");
        NumberTriangle[] currentRow = new NumberTriangle[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
          currentRow[i] = new NumberTriangle(Integer.parseInt(tokens[i]));
        }
        if (top == null) {
          top = currentRow[0];
        } else {
          for (int i = 0; i < prevRow.length; i++) {
            prevRow[i].setLeft(currentRow[i]);
            prevRow[i].setRight(currentRow[i + 1]);
          }
        }
        prevRow = currentRow;
      }
      line = br.readLine();
    }
    br.close();
    return top;
  }

  public static void main(String[] args) throws IOException {
    NumberTriangle mt = NumberTriangle.loadTriangle("input_tree.txt");
    System.out.println("Root of the triangle: " + mt.getRoot());
  }
}