public class MyHashing {

  private int seed;

  public static final int MODULO = 42;

  public MyHashing() {
  }

  public MyHashing(int seed) {
    this.seed = seed;
  }

  public int hash(int value) {
    int previous = this.seed;
    this.seed = value;
    return previous;
  }

  public int hash(char value) {
    int previous = this.seed;
    this.seed = value;
    return (previous + value) % MODULO;
  }

  public static int hash(String value) {
    int sum = 0;
    for (char c : value.toCharArray()) {
      sum += c;
    }
    return sum;
  }
}