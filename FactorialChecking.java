package ps_java;

import java.util.Scanner;

public class FactorialChecking {
	
	public static int factorial(int num) {
		
		int fact = 1;
		
		for (int i = 1; i <= num; i++) {
			
			fact = fact*i;			
		}
		
		return fact;
	}

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter a Number :");
		
		int n = scan.nextInt();
		
		System.out.println("The Factorial of the Number "+ n + " is : " + factorial(n));
		
		scan.close();

	}
	
}
