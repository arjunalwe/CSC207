public class Box<T> {

  private T item;

  public void set(T item) {
    this.item = item;
  }

  public T get() {
    return this.item;
  }

  public boolean isEmpty() {
    return this.item == null;
  }

  public static <T extends Comparable<T>> T max(T a, T b) {
    return a.compareTo(b) >= 0 ? a : b;
  }
}