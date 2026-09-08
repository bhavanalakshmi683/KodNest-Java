
import java.util.Scanner;

public class Practicesum2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String text = scanner.nextLine();
        text = text.toLowerCase();

        int vowelCount = 0;

        for (int i = 0; i <= text.length() - 1; i++) {

            if (text.charAt(i) == 'a'
                    || text.charAt(i) == 'e'
                    || text.charAt(i) == 'i'
                    || text.charAt(i) == 'o'
                    || text.charAt(i) == 'u') {

                vowelCount++;
            }
        }

        System.out.println("Vowels: " + vowelCount);
    }
}
