package number.pattern.programs;

public class Right_angle_triangle_program {

	public static void main(String[] args) {
		
		//Right angle triangle program
		
		for(int i=1;i<=5;i++) {
			
			for(int j=1;j<=i;j++) {
				
				System.out.print(j+" ");
				
				
			}
			
			System.out.println();
		}

		System.out.println();
		
		//inverted Right angle triangle program
		
		 for (int i = 5; i >= 1; i--) {
	     
	     for (int j = 1; j <= i; j++) {
	                System.out.print(j + " ");
	            }
	            System.out.println();
	        }
	}

}
