package runTimePolymorphism;

public class RunTimePolymorphism {
	
	public static void main(String[] args) {
		/*
		 * Polymorphism: we can perform single task in different ways is known as Polymorphism
		 * 
		 *      we can perform method overloading and method overriding in two types
		 *      
		 *       1)compile time polymorphism
		 *       2)runtime polymorphism
		 */
		
		Browser obj =new Chrome();//here the constructor will be chrome child class 
		obj.open();// it is not running at the compile time it is running at the runtime polymorphism
		//obj.open when you write a program it is referring the browser class means it is referring browser class at compile time

	}

}
