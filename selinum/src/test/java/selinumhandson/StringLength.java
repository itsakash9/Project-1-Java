package selinumhandson;

public class StringLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name = "Akash";
		char arr[] = name.toCharArray();
		int length = 0;
		for (char e : arr) {
			length++;
		}
		System.out.println(length);
	}

}
