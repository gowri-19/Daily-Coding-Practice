
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int t = scan.nextInt();

        while (t-- > 0) {
            String s = scan.next();

            int sum1 = 0;
            int sum2 = 0;

            for (int i = 0; i < 3; i++) {
                sum1 += s.charAt(i) - '0';
            }

            for (int i = 3; i < 6; i++) {
                sum2 += s.charAt(i) - '0';
            }

            System.out.println(sum1 == sum2 ? "YES" : "NO");
        }
    }
}
