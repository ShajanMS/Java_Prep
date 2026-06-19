package ps_java;

import java.util.Scanner;

public class SumofDigits {
	
	private static int sumDigi(int num) {
		
		int sum = 0;
		
		while (num>0) {
			
			int rem = num%10;
			
			sum = sum + rem;
			
			num = num/10;
			
		}
		
		return sum;
	}

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the numbers to get a sum of it :");
		
		int n = scan.nextInt();
		
		System.out.println(sumDigi(n));
		
		scan.close();

	}

}
