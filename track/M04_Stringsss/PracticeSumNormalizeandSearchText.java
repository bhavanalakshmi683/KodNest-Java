
import java.util.Scanner;

public class PracticeSumNormalizeandSearchText {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String sentence = scanner.nextLine();
        String keyword = scanner.nextLine();

        String fullsentence = sentence.trim().toLowerCase();
        String newkey = keyword.trim().toLowerCase();

        System.out.println("Normalized text: " + fullsentence);
        System.out.println("Contains keyword: " + fullsentence.contains(newkey));
    }
}
