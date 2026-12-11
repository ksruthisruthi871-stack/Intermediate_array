
import java.util.*;

public class MaxSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        long sum = 0;
        long currentValue = 0;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();

            sum += a[i];
            currentValue += (long) i * a[i];
        }

        long maxValue = currentValue;

        for (int i = 1; i < n; i++) {

            currentValue = currentValue + sum
                           - (long) n * a[n - i];

            maxValue = Math.max(maxValue, currentValue);
        }

        System.out.println(maxValue);
    }
}
