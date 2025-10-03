package Inheritance;

import com.amazon.giftcards.Arithmatic_Operations_Parent;

public class Single_Inheritance_Example extends Arithmatic_Operations_Parent {
	int mathsMarks=100;
	int socialMarks=90;
	
	public void total() {
		System.out.println("your total marks not available");
	}

	public static void main(String[] args) {
		/*
		 * Inheritance: The Concept inheritance is used "To extract all the properties and behavior from the parent class to child class is known as inheritance
		 * 
		 * Arithmatic_operation_parent--class--> in this there are methods like addition,subtraction,multiplication....variables.
		 * 
		 * child_class---> i want to do addition,do i need to create one more addition method----- yes you have tyo 
		 *             ----> so that's why to overcome the above issue inheritance concept came into existance.
		 *            -----> you can reuse the methods and variables using the concept of inheritance.
		 *                   
		 */
         
		
		
		
		/*
		 * How to extract that properties from the parent
		 * 
		 * we have to link the two classes to extract everything from the parent class
		 * 
		 * by using the "extend" keyword we will link the two classes 
		 */
		
		Arithmatic_Operations_Parent obj=new Arithmatic_Operations_Parent();
		System.out.println(obj.addition(15, 15));
		
		
		Single_Inheritance_Example obj1 =new Single_Inheritance_Example();
		  obj1.total();
	}

}
