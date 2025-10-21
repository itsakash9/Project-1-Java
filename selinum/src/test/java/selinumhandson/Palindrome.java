package selinumhandson;


public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "madamn";
		
		StringBuilder rev = new StringBuilder(str);
		  String reve = rev.reverse().toString();
		System.out.println(reve);
		
		
			if ( str.equals(reve) ) 
			{
			System.out.println("This is palindrom");	
			}
			else {
				
		System.out.println("This is not a palindrom");
		}
		}
}

	

