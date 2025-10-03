package com.amazon.giftcards;

public class ConstructorExample {
	
	/*
	 * Constructor=It means a method having a block of code
	 *            = the name constructor is called  when we create an instance in a class/outside the method is known as constructor
	 *            =when we call the constructor means -- allocate the memory
	 *            
	 *  Rules = Constructor name must and should have as its class name
	 *        = it must have no explicit return type
	 *        = we should not use the abstraction(hiding),and static in the constructor
	 *        
	 *  types = default constructor method without parameterized
	 *        = parameterized constructor method      
	 */
	
	/*creating default constructor method without parameterized
	
	ConstructorExample() {
		System.out.println(" you are creating default constructor");
	}
	*/
	//creating parameterized constructor
	
	ConstructorExample(int a,int b){
		int c;
		c=a+b;
		System.out.println(c);// it must have no explicit return type
	}
    
	public static void main(String[] args) {
		
		//ConstructorExample obj=new ConstructorExample();
		
		
		ConstructorExample obj=new ConstructorExample(10, 15);
	}

}
