
import java.util.*;

public class Replace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        int[] sorted = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            sorted[i] = a[i];
        }

        Arrays.sort(sorted);

        HashMap<Integer, Integer> map = new HashMap<>();
        int rank = 1;

        for (int i = 0; i < n; i++) {
            if (!map.containsKey(sorted[i])) {
                map.put(sorted[i], rank);
            }
            rank++;
        }

        for (int i = 0; i < n; i++) {
            a[i] = map.get(a[i]);
        }

        System.out.println(Arrays.toString(a));
    }
}
