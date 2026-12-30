
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int t = scan.nextInt();

        while (t-- > 0) {
            int a = scan.nextInt();
            int b = scan.nextInt();

            String s1 = scan.next();
            String s2 = scan.next();

            int c = 0;

            while (s1.length() < a+b) {
                if (s1.contains(s2)) {
                    break;
                }

                s1 = s1 + s1;
                c++;
            }

            if (s1.contains(s2)) {
                System.out.println(c);
            } else {
                System.out.println(-1);
            }
        }
    }
}
