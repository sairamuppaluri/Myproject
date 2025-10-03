package Java_Basic_programs;

import java.util.Arrays;

public class Finding_second_largest_number_in_an_array {

	public static void main(String[] args) {
		  
		int[] numbers = {6,9,10,23,32,78,99};
		
		Arrays.sort(numbers);
		System.out.println("finding second largest number in an array: " + numbers[numbers.length-2]);
		System.out.println("finding the length of an array:"+numbers.length);
		
		
		
		

	}

}
