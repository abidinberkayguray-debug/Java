import java.util.Arrays;
import java.util.Scanner;

public class WordSearch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] words = new String[5];

        System.out.print("Enter 5 words: ");
        for (int i = 0; i < words.length; i++) {
            words[i] = scanner.next();
        }

        System.out.print("Enter search keyword: ");
        String keyword = scanner.next();

        Arrays.sort(words);

        searchAndPrint(words, keyword);

        scanner.close();
    }

    public static void searchAndPrint(String[] words, String keyword) {
        System.out.print("Sorted Words: ");
        for (String word : words) {
            System.out.print(word + " ");
        }
        System.out.println();

        boolean found = false;
        for (int i = 0; i < words.length; i++) {
            if (words[i].equals(keyword)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Keyword '" + keyword + "' found.");
        } else {
            System.out.println("Keyword '" + keyword + "' not found.");
        }
    }
}
