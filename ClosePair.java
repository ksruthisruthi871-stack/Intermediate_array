
import java.util.*;

public class ClosePair {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        if (n < 2) {
            System.out.println("Pair not possible");
            return;
        }

        Arrays.sort(a);

        int left = 0;
        int right = n - 1;

        long minDiff = Long.MAX_VALUE;
        int first = 0;
        int second = 0;

        while (left < right) {

            long sum = (long) a[left] + a[right];
            long diff = Math.abs(sum - k);

            if (diff < minDiff) {
                minDiff = diff;
                first = a[left];
                second = a[right];
            }

            if (sum < k) {
                left++;
            } else if (sum > k) {
                right--;
            } else {
                break;
            }
        }

        System.out.println(first + " + " + second +
                           " = " + ((long) first + second));
    }
}
