package selinumhandson;

public class ReverseString 

	{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "Akash";
		String revsered = "";
		String count = "Will do it ";

		
		for (int i=name.length()-1;i>=0;i--) {
			
			revsered += name.charAt(i);
		}
		System.out.println("Revedsed is "+ revsered);	
		
		 if (revsered.equals(name)) {
				System.out.println("this is plaidorome");
			}
			else {
				System.out.println("this is not a plaidorome");
			}
		String count2 = count.replace(" ", ""); 
		System.out.println(count2.length());
		
		
		String name2 = "I Love Code";
		String revesered2 = "";
		//String name3 = name2.replace(" ","");


		for (int i=name2.length()-1; i>=0; i--){
			revesered2 +=name2.charAt(i);
		}
		System.out.println(revesered2);
	}
}

