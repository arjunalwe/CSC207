public class DigitSum {

    public static void main(String[] args) {
        System.out.println("digitSum(12345) = " + digitSum(12345));
    }

    public static int digitSum(int n) {
        long num = Math.abs((long) n);
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
}