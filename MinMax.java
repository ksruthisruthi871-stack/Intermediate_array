
import java.util.*;

public class MinMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int left = 0;
        int right = n - 1;
        int index = 0;

        while (left <= right) {

            if (index < n) {
                result[index++] = a[right--];
            }

            if (left <= right && index < n) {
                result[index++] = a[left++];
            }
        }

        System.out.println(Arrays.toString(result));
    }
}
