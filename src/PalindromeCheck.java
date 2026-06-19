import java.util.Scanner;

public class PalindromeCheck {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String str = scan.nextLine();

        String reverse = new StringBuilder(str).reverse().toString();

        if (str.equals(reverse)) {

            System.out.println(str + " is a palindrome");
        }
        else {

            System.out.println( str + " is not a palindrome");
        }
    }
}
