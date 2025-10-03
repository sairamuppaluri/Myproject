package abstract_class;

abstract class ExampleAbstractClass {

	public static void main(String[] args) {
		/*
		 * Abstraction:it means hiding the internal data and showing the functionality to the user 
		 *             is known as abstraction
		 *             
		 *  there are two ways to hide the data
		 *  1)abstract class:by using the abstract class we can hide the data 0-100%
		 *  2)interface:by using the interface we can hide the data 100%
		 *  
		 *  Rules for abstract class
		 *  
		 *  ==>A class which has keyword called "abstract"
		 *  ==>abstract class can have abstract methods and non abstract methods
		 *  ==> it cannot be instantiated
		 *  ==>it can have constructors and static methods too
		 *  ==>it can have the final method  
		 */

	}
	
	abstract void name();//this is abstract method and it doesn't have the body--without implementation
	
	public void name2() {//this is non abstract method, it should have the body--with implementation
		System.out.println("non abstract method");
	}

}
