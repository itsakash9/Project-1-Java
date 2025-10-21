package selinumhandson;
import java.util.*;

public class RemoveDuplicatesINArrayandCount {

	    public static void main(String[] args) {
	        // Sample input list of numbers
	        List<Integer> numbers = Arrays.asList(10, 20, 10, 30, 20, 10, 40, 30);
	        // Map to store count of each number
	        Map<Integer, Integer> countMap = new HashMap<>();
	        for (Integer num : numbers) {
	            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
	        }
	        // Print unique numbers
	        System.out.println("Unique numbers:");
	        for (Integer num : countMap.keySet()) {
	            System.out.println(num);
	        }
	        // Print count of each number
	        System.out.println("\nCount of each number:");
	        for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
	            System.out.println(entry.getKey() + " : " + entry.getValue());
	        }
	    }
	}

