import java.util.Scanner;

public class Test {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String str = scan.nextLine();

        String reverse = new StringBuilder(str).reverse().toString();

        System.out.println(reverse);

        }


    }
