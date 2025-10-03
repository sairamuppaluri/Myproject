package com.amazon.giftcards;

public class Control_LoopStatements {
	
   

	public static void main(String[] args) {
		
		
		/*
		 * CONTROL LOOP STATEMENTS
		 * 
		 * loop statements:Executes the code repeatedly
		 * there are 3 loop statements they are
		 * for,while,do while
		 * 
		 * 1)for loop
		 * 
		 * syntax:for(initialization;condition;increment/decrement){
		 *                 block of code;
		 *                 
		 *                }
		 */
		
		
		System.out.println("*******for loop**********");
		
		
		for(int a=1;a<=10;a++) {
			System.out.println("2*"+a+"="+2*a);
		}
		
		System.out.println("______________________________________ ");
		for(int c = 1;c<=10;c++) {
			System.out.println("sai is good in java");
		
			
			for(int a = 1;a<=10;a++) {
				System.out.println(a=a+10);
			
				
			}
		}
		int n = 2;
	for(int i=0;i<=n;i++) {
			
			for(int k=1;k<=n;k++) {
				System.out.print(i+" ");
				System.out.println(k);
			}
			
		}
		
		
		System.out.println("*****for each******");
		/*
		 * for each: it is used for "to traverse the data"(data in the sense only arrays and collections)
		 * syntax:for(dataType variableName:array/collections){
		 *      block of code;
		 *      }
		 */
		
		String[] names= {"jayaram","tirupalamma","sai","ram",};
		for(String listNames:names) {
			System.out.println(listNames);
			
		}
		
	
		
		
		System.out.println("*****while loop******");
		
		/*
		 * while loop: it is used for "if we dont the count of loop how many times it should run
		 * 
		 * syntax:while(condition){
		 *          statement+increment/decrement;
		 *          }
		 */
		
		int h=1;
		while(h<=7){
			System.out.println("while loop is same as for loop");
		h=h+1;
		}
		
		/*
		 * do while loop:
		 * 
		 * syntax:do{
		 * block of code
		 * }while(condition);
		 */
		
		System.out.println("***** dowhile loop******");
		int d=5;
		do {
			System.out.println(d);
			d=d+1;
		}while(d<=20);
		
	}
	
}


