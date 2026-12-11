
import java.util.*;

public class NonAdj {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        long prev2 = 0;
        long prev1 = 0;

        for (int i = 0; i < n; i++) {

            long include = a[i] + prev2;
            long exclude = prev1;

            long current = Math.max(include, exclude);

            prev2 = prev1;
            prev1 = current;
        }

        System.out.println(prev1);
    }
}
