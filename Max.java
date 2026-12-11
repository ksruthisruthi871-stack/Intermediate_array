
import java.util.*;

public class Max {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();

            map.put(a[i], map.getOrDefault(a[i], 0) + 1);
        }

        int maxFrequency = 0;
        int answer = Integer.MAX_VALUE;

        for (int key : map.keySet()) {

            int frequency = map.get(key);

            if (frequency > maxFrequency) {
                maxFrequency = frequency;
                answer = key;
            }
            else if (frequency == maxFrequency && key < answer) {
                answer = key;
            }
        }

        if (n == 0) {
            System.out.println("Array is empty");
        } else {
            System.out.println(answer);
        }
    }
}
