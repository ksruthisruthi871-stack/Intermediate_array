
import java.util.*;

public class Triplets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        Arrays.sort(a);

        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < n - 2; i++) {

            if (i > 0 && a[i] == a[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int sum = a[i] + a[left] + a[right];

                if (sum == 0) {
                    result.add(Arrays.asList(
                        a[i], a[left], a[right]
                    ));

                    left++;
                    right--;

                    while (left < right && a[left] == a[left - 1]) {
                        left++;
                    }

                    while (left < right && a[right] == a[right + 1]) {
                        right--;
                    }
                }
                else if (sum < 0) {
                    left++;
                }
                else {
                    right--;
                }
            }
        }

        System.out.println(result);
    }
}
