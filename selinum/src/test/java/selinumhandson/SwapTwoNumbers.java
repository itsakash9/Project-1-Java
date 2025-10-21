package selinumhandson;

public class SwapTwoNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a = 20;
		int b = 30;
		
		int c = 40;
		int d = 50;
		
		System.out.println("Before Swapping a=" +a);
		System.out.println("Before Swapping b=" +b);
		a = a-b;
		b = a+b;
		a = b-a;
		
		System.out.println("After Swapping a=" + a);
		System.out.println("After Swapping b=" + b);
		
		System.out.println("Before Swapping c=" +c);
		System.out.println("Before Swapping d=" +d);
		c = c*d;
		d = c/d;
		c = c/d;
		
		System.out.println("After Swapping c=" + c);
		System.out.println("After Swapping d=" + d);
																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																		
	}

}
