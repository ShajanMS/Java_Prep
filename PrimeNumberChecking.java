package ps_java;

import java.util.Scanner;

public class PrimeNumberChecking {
	
	public static boolean Prime (int n) {
		
		if (n<=1) {
			
			return false;
		}
		
		for (int i=2; i<=Math.sqrt(n); i++) {
			
			if (n%i == 0) {
				
				return false;
			}
		}
		
		return true;
	}

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter a Number : ");
		
		int num = scan.nextInt();
		
		if (Prime(num)) {
			
			System.out.println("The Given Number is Prime");
			
		} else {
			
			System.out.println("The Given Number is Not Prime");

		}
		scan.close();
	}

}
