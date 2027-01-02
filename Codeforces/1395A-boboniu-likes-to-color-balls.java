import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long r = sc.nextLong();
            long g = sc.nextLong();
            long b = sc.nextLong();
            long w = sc.nextLong();

            long odd = r % 2 + g % 2 + b % 2 + w % 2;
            boolean canOperate = r > 0 && g > 0 && b > 0;

            if (odd <= 1 || (odd >= 3 && canOperate)) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}