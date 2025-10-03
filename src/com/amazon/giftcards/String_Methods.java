package com.amazon.giftcards;

public class String_Methods {

	public static void main(String[] args) {
		
		
		System.out.println("***********length mthd*********");
		String name = "michael";
		// to find the length of a string using length method 
	System.out.println(name.length());
	
	
	//UPPER CASE method: converts the string into upper case
		System.out.println("**********upper case mthd*******");
		System.out.println(name.toUpperCase());
		
		
		
		//LOWER CASE method: converts the string into lower case
		System.out.println("********lower case mthd*****");
		System.out.println(name.toLowerCase());
		
		
		//charAt() method is used for identifying the index number of the alphabet in the string
		System.out.println("******charAt()*********");
		System.out.println(name.charAt(2));
		
		System.out.println(name.charAt(4));
		


	/*
	 * index method it starts with Zero,this method is used to find the value of single charecter in a string
	 */
	
	System.out.println("******indx mthd*********");
	System.out.println(name.indexOf('h'));
	System.out.println("\n");
	for(int i=6;i<=name.length()-1;i--) {   // reversing the string without using reverse method
		System.out.println(name.charAt(i));
	}
	
	//concatination mathod: used to combine both the strings 
	System.out.println("*******concat mthd******");
	String name1 = name.concat(" is a great dancer");//here we have to declare new variable with different name
	
	System.out.println(name1);
	
	// concating the two strings without using concat method
	
	System.out.println("************without using concatination adding two strings************");
	System.out.println("michael"+"jackson");//this is one way without initializing the variable printing two string by not using concatenation
	System.out.println(name+" is a best singer");//this is another way with initializing the variable printing two string by not using concatenation
	
	
	
	// To print alternative characters of string very very very important in interview
	System.out.println("********printing alternative characters of string***********");
	for( int i=0;i<=name.length();i=i+2) {     // length method is very significant to reverse the string and for alternative characters to print
		System.out.print(name.charAt(i));
	}
		System.out.print("\n");
	  for (int i = 1; i < name.length(); i =i+ 2) { 
          System.out.print(name.charAt(i)); 
      } 
	
	 
	
	}

}
