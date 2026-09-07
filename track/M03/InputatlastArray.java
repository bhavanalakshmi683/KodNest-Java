
import java.util.Scanner;

public class InputatlastArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int b[] = new int[a.length + 1];
        int element = sc.nextInt();

        for (int i = 0; i < n; i++) {
            b[i] = a[i];
        }
        b[b.length - 1] = element;

        for (int i : b) {
            System.out.print(i + " ");
        }

        sc.close();
    }
}
