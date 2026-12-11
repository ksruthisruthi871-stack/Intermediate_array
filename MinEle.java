
import java.util.*;

public class MinEle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int x = sc.nextInt();
        int y = sc.nextInt();

        int lastX = -1;
        int lastY = -1;
        int minDistance = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            if (a[i] == x) {
                lastX = i;

                if (lastY != -1) {
                    minDistance = Math.min(minDistance, Math.abs(lastX - lastY));
                }
            }

            if (a[i] == y) {
                lastY = i;

                if (lastX != -1) {
                    minDistance = Math.min(minDistance, Math.abs(lastX - lastY));
                }
            }
        }

        if (minDistance == Integer.MAX_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(minDistance);
        }
    }
}
