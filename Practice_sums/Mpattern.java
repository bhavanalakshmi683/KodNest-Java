
public class Mpattern {

    public static void drawPatternM(int size) {

        for (int i = 1; i <= size; i++) {

            for (int j = 1; j <= size; j++) {

                if (j == 1 || j == 5) {
                    System.out.print("*");
                } else if (i == 2) {
                    if (j == 2 || j == 4) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                } else if (i == 3 && j == 3) {
                    System.out.print("*");

                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        int size = 5;
        drawPatternM(size);
    }
}
