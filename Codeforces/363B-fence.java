
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int sum = 0;

        // First window
        for (int i = 0; i < k; i++) {
            sum += a[i];
        }

        int min = sum;
        int ans = 1;

        // Sliding window
        for (int i = k; i < n; i++) {

            sum = sum + a[i] - a[i - k];

            if (sum < min) {
                min = sum;
                ans = i - k + 2;
            }
        }

        System.out.println(ans);
    }
}
