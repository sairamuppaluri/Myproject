package com.amazon.giftcards;

public class String_reverse {

	public static void main(String[] args) {

			
			String name ="My name";
			
			//stores the reverse of given string
			 String reverseStr ="";
			 
			 //Iterate through the string from last and add each character to variable reversedStr

			 for(int i=name.length()-1;i>=0;i--) {
				
				 reverseStr = reverseStr+name.charAt(i);
				
			 }
			 
			 //prints the original string

			 System.out.println("original string name given:" + name);			
			 
			 //prints the reverse string
			 
			 System.out.println("printing reverse string:" + reverseStr);
		

	
	        for(int i=6; i<=name.length()-1;i--) {    //another way using index concept 
	        	System.out.println(name.charAt(i));
	        }


	}

}
