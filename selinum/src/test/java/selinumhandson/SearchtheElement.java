package selinumhandson;

public class SearchtheElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = {2,3,4,5,6,7};
		int value = 30;
		boolean status = false;
		
		for(int x:arr) 
		{
			if (x==value)
			{
				status = true;
	
			}
					}
		if (status )
		{
			System.out.println("Elemt found");

		}
		else {
			System.out.println("Elemt not found");
		}
			
		
		}
	}




