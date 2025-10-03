package com.amazon.giftcards;

public class Concatination_method {

	public static void main(String[] args) {
	// There are two ways to concat the strings: 1) By using the +or+, 2) By using concat() method
	// first way using +or+	
		String s1 ="hello";
		String s2 ="world";
		
		System.out.println(s1+" "+s2);
		
		System.out.println("---------------------"); 
		
	//second way using concat() method	
	String name = "sairam";
	name = name.concat(" is a goodboy");
	
	System.out.println(name);
	System.out.println("-------------------------------");
 
	//trying to concat single letters	
	String alph = "A B C D";
	String inte = " 1 2 3 4";
	 
	String mix = alph.concat(inte);
	System.out.println(mix);
	System.out.println("------------------------");
	

	
	
	
	//another way to concat first string to add after the second string   
	
	String str =".com";
	String str1 = "google".concat(str);
	
	System.out.println(str1);

	}

}
