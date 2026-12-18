
public class Templepattern {

    public static void main(String[] args) {
        // Define the number of rows for the pencil pattern
        int n = 5;
        // Call method to print the pencil pattern
        printPencilPattern(n);
    }

    // Method to print the pencil pattern
    static void printPencilPattern(int n) {
        for (int i = 1; i <= n; i++) {

            for (int k = n - i; k > 0; k--) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            for (int m = 1; m < i; m++) {
                System.out.print("*");
            }

            System.out.println();
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n + 4; j++) {
                if (j == 1 || j == n + 4 || i == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
