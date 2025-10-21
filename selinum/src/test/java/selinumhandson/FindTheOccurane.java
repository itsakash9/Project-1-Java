package selinumhandson;

public class FindTheOccurane {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	String input = "Automation";
	char tofind = 'a';
	int count = 0; 
	
	/*
	 * String commonformat = input.toLowerCase();
	 
	
	int inputlength = commonformat.length();
	String tofindString = Character.toString(tofind);
	
	  String tofindremoved = commonformat.replace(tofindString, "");
	  
	  tofindremoved.length();
	
	System.out.println(inputlength-tofindremoved.length());
	*/
	
	String inputlow = input.toLowerCase();
	
	for (int i=0; i<inputlow.length();i++) {
		if (inputlow.charAt(i) == tofind) {
			count++;
		}
	}
	System.out.println(count);
	
	}

}
