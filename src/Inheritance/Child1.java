package Inheritance;

public class Child1 extends Parent1 {
	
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
		
		Parent1 obj=new Parent1();
		System.out.println(obj.addition(25, 15));//this includes only the methods and variables available in parent class only
		
		Child1 obj1=new Child1();
		System.out.println(obj.addition(30, 67));//this includes all methods and variables in both parent and child class
	    obj1.total();
		
	
		
	}

}
