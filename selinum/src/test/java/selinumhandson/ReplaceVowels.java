package selinumhandson;

public class ReplaceVowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "AutomAEIOUtion testing";
		char inputchar [] = input.toCharArray();
		int count = 0;
		
		for (int i=0; i<input.length(); i++) {
			if (input.charAt(i) == 'A' || input.charAt(i) == 'E' || input.charAt(i) == 'I' ||
					input.charAt(i) == 'O' || input.charAt(i) == 'U') 
				//count ++;	
				inputchar[i] ='*';
		}
		//for (int i=0; i<input.length(); i++) {
		System.out.print(inputchar);
					
	}
	}
//}


