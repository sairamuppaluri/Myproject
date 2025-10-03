package Java_Basic_programs;

public class Factorial_program {

	public static void main(String[] args) {
		
		
		int  num=5;
		
		int factorial=1;
		
		for(int i=1;i<=5;i++) { 
			//i=1,1<=5 condition true, statement: factorial =1, 1*i, where i=1 then 1*1=1, i++ now i value is incremented by 1 antey 1+1= 2 antey i value 2
			//i=2,2<=5 condition true, statement: factorial =1, 1*i, where i=2 then 1*2=2,
			//i=3,3<=5 condition true, statement: factorial =2, 2*i, where i=3 then 2*3=6,
			//i=4,4<=5 condition true, statement: factorial =6, 6*i, where i=4 then 6*4=24,
			//i=5,5<=5 condition true, statement: factorial =24,24*i, where i=5 then 24*5=120,
			
			
			
			factorial=factorial*i;
			
		}
		
		System.out.println("Factorial number is:"+ factorial);
		
		
		}

	}


