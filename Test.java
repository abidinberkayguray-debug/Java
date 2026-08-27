import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.printf("%-10s%-10s%n", "i", "m(i)");
        for (int i = 1; i <= n; i++) {
            System.out.printf("%-10d%-10.4f%n", i, m(i));
        }
    }

    public static double m(int i) {
        double sum = 0;
        for (int j = 1; j <= i; j++) {
            sum += (double) j / (2 * j + 1);
        }
        return sum;
    }
}
