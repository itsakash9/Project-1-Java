
public class sumaalestnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int a = 10;
		int b = 20;
		int c = 30;
		
		int large = (a>b && a>c ? a : (b>a && b>c ? b: c));
		
		System.out.println("largest number is" + large);
		
		
		
	}

}
