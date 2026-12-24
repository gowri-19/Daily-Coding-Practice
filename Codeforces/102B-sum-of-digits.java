import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String n = scan.next();
        int c = 0;

        while (n.length() > 1) {

            int sum = 0;

            for (int i = 0; i < n.length(); i++) {
                sum += n.charAt(i) - '0';
            }

            n = String.valueOf(sum);
            c++;
        }

        System.out.println(c);
    }
}