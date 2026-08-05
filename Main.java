import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void searchAndPrint(String[] words, String keyword) {
        System.out.print("Sorted Words: ");
        for (String word : words) {
            System.out.print(word + " ");
        }
        System.out.println();

        boolean found = false;
        for (String word : words) {
            if (word.equals(keyword)) {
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

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] words = new String[5];
        System.out.print("Enter 5 words: ");
        for (int i = 0; i < 5; i++) {
            words[i] = input.next();
        }
        System.out.print("Enter search keyword: ");
        String keyword = input.next();
        Arrays.sort(words);
        searchAndPrint(words, keyword);
    }
}
