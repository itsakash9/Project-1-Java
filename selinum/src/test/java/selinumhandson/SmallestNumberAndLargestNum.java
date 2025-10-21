package selinumhandson;

import java.util.Arrays;

public class SmallestNumberAndLargestNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr [] = {1,2,4,5,9};
		
		int smallest = Integer.MAX_VALUE;
		int large=0;
		
		for (int i=0; i<arr.length;i++) {
			
			if (arr[i] < smallest ) {
			smallest = arr[i];
			}
			else {
				large = arr[i];
			}
		}
		System.out.println("Smallest number is" + smallest);
		System.out.println("Largest number is" + large);
		Arrays.sort(arr);
		System.out.println("Smallest number is" + arr[0]);
	}
}
				
		
			
	

