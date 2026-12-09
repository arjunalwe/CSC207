import java.util.Objects;

public class Gotchas {

  private String name = "";

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public static int[][] deepCopy(int[][] grid) {
    int[][] copy = new int[grid.length][];
    for (int i = 0; i < grid.length; i++) {
      copy[i] = grid[i].clone();
    }
    return copy;
  }

  public static boolean sameValue(Integer a, Integer b) {
    return Objects.equals(a, b);
  }
}