package ps_java;

import java.util.Scanner;

public class VowelsCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the Value : ");
		
		String str = scan.nextLine();
		
		str = str.toLowerCase();
		
		int count = 0;
		
		for (int i = 0; i<str.length(); i++) {
			
			char CH = str.charAt(i);
			
			if (CH =='a'|| CH =='e'|| CH =='i'|| CH =='o'|| CH =='u') {
				
				count ++;
				
			}
			
		}
		
		System.out.println(count);
		
		scan.close();
	}

	
}
