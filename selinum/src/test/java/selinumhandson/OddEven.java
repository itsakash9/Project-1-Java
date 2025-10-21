package selinumhandson;

public class OddEven {

	public static void main(String[] args) {
		int arr[] = {2,4,6,8,9,3};
		
		
		for(int i:arr) 
		{
			if (i%2 == 0) {
				System.out.println("Even Numbers are"+i);
			}
			else {
				System.out.println("Odd Numbers are" +i);
			}
		}
		
	}

}
