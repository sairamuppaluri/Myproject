package com.amazon.giftcards;

public class Childof_Arithmatic_Operations {

	public static void main(String[] args) {
		Arithmatic_Operations_Parent obj =new Arithmatic_Operations_Parent();
		
		System.out.println(obj.addition(10, 30));
		System.out.println(obj.addition(20, 40));
		System.out.println("********changing to uppercase**********");
		System.out.println(obj.toUppercase("sairam"));
		System.out.println(obj.toLowerCase("SAIRAM"));

		//these all are calling methods from the parent class of Arithmatic_Operations
	}

}
