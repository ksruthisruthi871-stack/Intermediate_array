
import java.util.*;

public class MinimumSwapsToGroupElements {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        int good = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] <= k) {
                good++;
            }
        }

        if (good <= 1) {
            System.out.println(0);
            return;
        }

        int bad = 0;

        // Count bad elements in first window
        for (int i = 0; i < good; i++) {
            if (a[i] > k) {
                bad++;
            }
        }

        int minSwaps = bad;

        // Slide the window
        for (int i = good; i < n; i++) {

            if (a[i - good] > k) {
                bad--;
            }

            if (a[i] > k) {
                bad++;
            }

            minSwaps = Math.min(minSwaps, bad);
        }

        System.out.println(minSwaps);
    }
}
