package selinumhandson;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = {2,2,3,4,4,5,5};
		int j =1;
		for (int i = 0; i<arr.length-1; i++) {
			if (arr[i] != arr[i+1]) {
				arr[j] = arr[i+1];
				j++;
			}		
		}
		//System.out.println(j);
		for (int i = 0; i<j; i++) {
			System.out.print(arr[i]);
		}
	}
}

