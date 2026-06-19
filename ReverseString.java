package ps_java;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan =  new Scanner(System.in);
		
		System.out.println("Enter a Value : ");
		
		String str = scan.nextLine();
		
		String reverse = new StringBuilder(str).reverse().toString();
		
		System.out.println("The Reversed value is " + reverse);
		
		scan.close();

	}

}
