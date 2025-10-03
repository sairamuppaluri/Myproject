 package Java_Basic_programs;

public class PrimeNumber_programmes {

	public static void main(String[] args) {
		
		int i,number,count;
		System.out.println("prime numbers from 1 to 100");
		
		for(number =1; number<=100; number++) {
			count=0;
			
			for(i=2; i <=number/2; i++)	{
				
				if(number % i==0)
				{
					count++;
				
				break;
				}
			}
			   if(count==0 && number !=1 )
			   {
				   System.out.print(number + " ");
			   }
		}
	}
}



			   
			
		
		

	



