
import java.util.*;

public class MaxDis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        HashMap<Integer, Integer> map = new HashMap<>();

        int maxDistance = 0;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();

            if (!map.containsKey(a[i])) {
                map.put(a[i], i);
            } else {
                int distance = i - map.get(a[i]);

                maxDistance = Math.max(maxDistance, distance);
            }
        }

        System.out.println(maxDistance);
    }
}
