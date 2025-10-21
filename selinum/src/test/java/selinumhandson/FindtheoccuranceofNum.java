package selinumhandson;

public class FindtheoccuranceofNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = {2,2,3,4,5,6};
		int ele = 2;
		int count = 0;
		
		for (int i : arr) {
			if (i == ele) {
				count ++;
			}
		}
		System.out.println(count);
		
		
	}
}

