
import java.util.*;

public class MedianOfTwoSortedArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int[] b = new int[m];

        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        // Binary search on the smaller array
        if (a.length > b.length) {
            int[] temp = a;
            a = b;
            b = temp;
        }

        int low = 0;
        int high = a.length;

        while (low <= high) {

            int cut1 = (low + high) / 2;
            int cut2 = (n + m + 1) / 2 - cut1;

            int left1 = (cut1 == 0)
                    ? Integer.MIN_VALUE : a[cut1 - 1];

            int right1 = (cut1 == a.length)
                    ? Integer.MAX_VALUE : a[cut1];

            int left2 = (cut2 == 0)
                    ? Integer.MIN_VALUE : b[cut2 - 1];

            int right2 = (cut2 == b.length)
                    ? Integer.MAX_VALUE : b[cut2];

            if (left1 <= right2 && left2 <= right1) {

                if ((n + m) % 2 == 0) {
                    double median =
                        ((long) Math.max(left1, left2)
                        + Math.min(right1, right2)) / 2.0;

                    System.out.println(median);
                } else {
                    System.out.println(
                        Math.max(left1, left2)
                    );
                }

                return;
            }

            else if (left1 > right2) {
                high = cut1 - 1;
            }

            else {
                low = cut1 + 1;
            }
        }

        System.out.println("Invalid input");
    }
}
