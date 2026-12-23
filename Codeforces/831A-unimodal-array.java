import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }
        int i = 1;
        while (i < n && arr[i] > arr[i - 1]) {
            i++;
        }
        while (i < n && arr[i] == arr[i - 1]) {
            i++;
        }
        while (i < n && arr[i] < arr[i - 1]) {
            i++;
        }
        if (i == n) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}