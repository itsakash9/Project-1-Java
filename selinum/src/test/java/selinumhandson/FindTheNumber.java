package selinumhandson;

public class FindTheNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


	int num[] = {2,3,4,5,6,7,7,7,9};
	int numbertobefound = 7;
	boolean found = false;
	
	for (int i:num) {
		if (numbertobefound == i){
		found = true;
		break;
	}
	}
	 if (found){
	System.out.println("Number found");
	}
	else{
	System.out.println("Number not found");
	}

	}

}
