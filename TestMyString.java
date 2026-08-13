import java.util.Scanner;

public class TestMyString {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a string: ");

    String text = input.nextLine();
    MyString ms = new MyString(text);
    System.out.println("Length is " + ms.length());
    System.out.println("Vowels count is " + ms.countVowels());
    if (ms.isPalindrome())
      System.out.println("The string is a palindrome");
    else
      System.out.println("The string is not a palindrome");
  }
}

class MyString {
  private String str;

  public MyString(String str) {
    this.str = str;
  }

  public int length() {
    return str.length();
  }

  public int countVowels() {
    int count = 0;
    for (int i = 0; i < str.length(); i++) {
      char c = Character.toLowerCase(str.charAt(i));
      if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
        count++;
      }
    }
    return count;
  }

  public boolean isPalindrome() {
    String s = str.toLowerCase();
    int left = 0;
    int right = s.length() - 1;
    while (left < right) {
      if (s.charAt(left) != s.charAt(right)) {
        return false;
      }
      left++;
      right--;
    }
    return true;
  }
}
