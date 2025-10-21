package selinumhandson;

import java.util.Arrays;

public class Secondlargestnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr [] = {1,2,4,5,9};
		
		Arrays.sort(arr);
		
		System.out.println(arr[arr.length-2]);
	}

}
