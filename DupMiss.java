
import java.util.*;

public class DupMiss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        int[] frequency = new int[n + 1];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            frequency[a[i]]++;
        }

        int duplicate = -1;
        int missing = -1;

        for (int i = 1; i <= n; i++) {

            if (frequency[i] == 2) {
                duplicate = i;
            }

            if (frequency[i] == 0) {
                missing = i;
            }
        }

        System.out.println("Duplicate: " + duplicate);
        System.out.println("Missing: " + missing);
    }
}
