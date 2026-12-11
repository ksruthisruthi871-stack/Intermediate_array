
import java.util.*;

public class MinNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        if (n <= 1) {
            System.out.println(0);
            return;
        }

        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < n - 1; i++) {

            if (i > farthest) {
                break;
            }

            farthest = Math.max(
                farthest,
                (int) Math.min((long) n - 1, (long) i + a[i])
            );

            if (i == currentEnd) {

                jumps++;
                currentEnd = farthest;

                if (currentEnd >= n - 1) {
                    break;
                }

                if (currentEnd == i) {
                    System.out.println(-1);
                    return;
                }
            }
        }

        if (currentEnd >= n - 1) {
            System.out.println(jumps);
        } else {
            System.out.println(-1);
        }
    }
}
