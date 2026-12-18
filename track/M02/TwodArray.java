
import java.util.Scanner;

public class TwodArray {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int a[][] = new int[3][5];

        // Taking input
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 4; j++) {
                a[i][j] = scan.nextInt();
            }
        }

        // Printing array elements
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 4; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        scan.close();
    }
}
