package com.amazon.giftcards;

public class Type_Casting {

	public static void main(String[] args) {
		/*
		 * TYPE CASTING: There are two types of Typecasting they are
		 * 
		 *  1) Widening casting 2) Narrow casting
		 *  
		 *  widening casting: this casting will converts from smaller size to bigger size 
		 *  
		 *  i.e..
		 *  
		 *  byte--short--char--int--long--float--double.
		 *   1------2------2-----4-----8-----4------8 ======= memory occupation for this data types.
		 *   
		 *   Narrow Casting: this casting will converts bigger size to smaller size
		 *   
		 *   i.e..
		 *   
		 *   double--float--long--int--char--short--byte.
		 *    8-------4------8-----4----2------2-----1.
		 */
		
		//widening casting
	System.out.println("********Widening casting*********");	
		byte percentage = 98;
		System.out.println(percentage);
	//converting this into widening casting.( Que for you--does it convert or not? yes it will convert cause widening process can applicable here) 
		
			float percentagewithfloat = percentage;
		System.out.println(percentagewithfloat);
		
		//Narrow casting
		 System.out.println("********Narrow casting*********");
		double x = 30;
		System.out.println(x);
	//converting this into narrow casting.( Que for you--does it convert or not? yes it will convert cause Narrow process can applicable here) 
		  long y = (long)x;// in narrow casting you have to mention the data type infront of variable.
		  
		 
		 System.out.println(y);
		 
		
		

	}

}
