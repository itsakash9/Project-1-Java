package selinumhandson;

public class ReversedNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int a = 123456789;
		int reversed = 0;
		
		System.out.println("Before Reversing"+a);
		while (a!=0) {
			reversed = reversed*10;
			reversed += a %10;
			a = a/10;	
		}
		
		System.out.println("After Reversing"+reversed);

	}

}
