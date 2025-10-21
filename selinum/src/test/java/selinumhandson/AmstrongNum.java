package selinumhandson;

import java.util.Scanner;

public class AmstrongNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//System.out.println("Enter the number");
		//Scanner sc = new Scanner(System.in);
		
		//int  num = sc.nextInt();
		//int org = num , remainder, result = 0;
		int num = 15323, org, remainder, result = 0;
		org = num;
		
		while (org !=0) {
			remainder = org%10;
			result +=Math.pow(remainder, 3);
			org /=10;
		}
		if (result == num ) {
			System.out.println(result+ " :-"+"this is amstrong num");
		}
		else {
			System.out.println(result+ " :-" + "this is not amstrong num");
		}
	
	}

}
