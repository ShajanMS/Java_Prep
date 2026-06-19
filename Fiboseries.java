package ps_java;

import java.util.Scanner;

public class Fiboseries {

	public static void fibo (int num) {
		
		int ft = 0;
		int st = 1;
		
		for (int i = 0; i <= num; i++) {
		
			System.out.println(ft + "");
			
			int nt = ft + st;
			
			ft = st;
			
			st = nt;
				
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the N Value : ");
		
		int n = scan.nextInt();
		
		fibo(n);

		scan.close();
	}

}
