package Java_Basic_programs;

public class PrimeNumbers_1to100 {

	public static void main(String[] args) {
		int i, j, count;
		
		for(i=2; i<=100; i++) {
        count = 0;
        
		for(j=2; j<=Math.sqrt(i);j++)
		{
			if(i % j ==0) {
				count += 1;
				break;
			}
		}
		   if(count ==0 && i !=1)
		   {
			   System.out.print(i + " ");
		   }
		}

	}

}
