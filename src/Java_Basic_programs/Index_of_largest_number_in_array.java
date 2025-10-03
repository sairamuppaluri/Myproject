package Java_Basic_programs;

public class Index_of_largest_number_in_array {
	
	public static void main(String[] args) {
		
		int[] arr = {3,34,65,54,35};
		int  max = arr[0],index=0;
		
		for(int i =1;i<arr.length;i++) {
			
			if(arr[i]>max) {
				max =arr[i];
				index=i;
				
			}
			
		}
		
		
		System.out.println("index of largest:" + index);
	}

}
