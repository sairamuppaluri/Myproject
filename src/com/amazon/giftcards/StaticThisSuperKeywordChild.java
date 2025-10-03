package com.amazon.giftcards;

public class StaticThisSuperKeywordChild extends ThisKeywordParent {
	
	String name="sairam";
	
	public void getnames() {
		System.out.println(this.name);
		System.out.println(super.name1);
	}
	
	public static void main(String[] args) {
		
		/*
		 * 	"this" keyword:it is used to refer the current class methods and variables
		 * 
		 *  rules: 1)this can be used to refer the current class instance variables 
		 *         2)can be used to get the current class method
		 *         3)can be used to invoke the class constructor
		 *         4)we can use this to pass as an argument in the method constructor 
		 * without creating an object we can use the current class method instance variables amd methods
		 *
		 */
		
		/*
		 * "super" keyword:it is used to refer the parent class methods and variables
		 * 
		 * rules:1)this can be used to refer the parent class instance variables and methods
		 *       2)we can invoke the parent constructor as well
		 */   
		
		StaticThisSuperKeywordChild obj=new StaticThisSuperKeywordChild();
		System.out.println(obj.name);//referring variables from the current instance class 
		System.out.println(obj.name1);//referring the variable from the parent 
		System.out.println("****************************");
		obj.getnames();/*
		                referring the method from the current class but in that method both the
		                current class instance variable and parent class instance variables have kept so thats
		                why again names have printed.
		             
	                    	
		
		
		/*
		 * final keyword: it can be used to restrict the user: to don't change the variables,methods,classes
		 * 
		 * it wont allow also  gu
		 */
		
		
	}

}
