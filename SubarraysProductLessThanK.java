
import java.util.*;

public class SubarraysProductLessThanK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        if (k <= 1) {
            System.out.println(0);
            return;
        }

        int left = 0;
        long product = 1;
        long count = 0;

        for (int right = 0; right < n; right++) {

            product *= a[right];

            while (product >= k && left <= right) {
                product /= a[left];
                left++;
            }

            count += right - left + 1;
        }

        System.out.println(count);
    }
}
