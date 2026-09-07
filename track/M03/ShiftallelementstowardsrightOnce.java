
import java.util.Scanner;

public class ShiftallelementstowardsrightOnce {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int temp = a[a.length - 1];

        for (int i = a.length - 2; i >= 0; i--) {
            a[i + 1] = a[i];
        }
        a[0] = temp;

        for (int i : a) {
            System.out.print(i + " ");
        }

        sc.close();
    }

}
