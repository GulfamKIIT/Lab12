import java.util.Scanner;

public class StringOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        System.out.println("\nAfter changing case: " + changeCase(str));

        System.out.print("Reverse (without function): ");
        for (int i = str.length() - 1; i >= 0; i--) {
            System.out.print(str.charAt(i));
        }

        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println("\nReverse (using function): " + reversed);

        System.out.print("\nEnter second string for comparison: ");
        String str2 = sc.nextLine();
        int diff = Math.abs(str.compareTo(str2));
        System.out.println("Difference between ASCII values: " + diff);


        System.out.print("\nEnter string to insert: ");
        String insertStr = sc.nextLine();
        String result = str + " " + insertStr;
        System.out.println("After insertion: " + result);

        System.out.println("\nUppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());

        System.out.print("\nEnter a character to search: ");
        char ch = sc.next().charAt(0);

        int position = str.indexOf(ch);
        if (position != -1) {
            System.out.println("Character found at position: " + (position + 1));
        } else {
            System.out.println("Character not present");
        }

        sc.nextLine();

        String rev = new StringBuilder(str).reverse().toString();
        if (str.equalsIgnoreCase(rev)) {
            System.out.println("\nString is palindrome");
        } else {
            System.out.println("\nString is not palindrome");
        }

        int vowels = 0, consonants = 0, words = 0;

        String lower = str.toLowerCase();

        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);

            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vowels++;
            } else if (c >= 'a' && c <= 'z') {
                consonants++;
            }
        }

        words = str.trim().split("\\s+").length;

        System.out.println("\nNo. of words: " + words);
        System.out.println("No. of vowels: " + vowels);
        System.out.println("No. of consonants: " + consonants);

        sc.close();
    }


    public static String changeCase(String str) {

        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isLowerCase(ch)) {
                result += Character.toUpperCase(ch);
            } else if (Character.isUpperCase(ch)) {
                result += Character.toLowerCase(ch);
            } else {
                result += ch;
            }
        }
        return result;
    }
}
