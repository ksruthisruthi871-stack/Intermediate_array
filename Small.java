
import java.util.*;

public class Small {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int missing = 1;

        while (true) {
            boolean found = false;

            for (int i = 0; i < n; i++) {
                if (a[i] == missing) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                break;
            }

            missing++;
        }

        System.out.println(missing);
    }
}
