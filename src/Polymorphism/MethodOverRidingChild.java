package Polymorphism;

public class MethodOverRidingChild extends MethodOverRidingParent  {
	
	public void Rbi() {
		System.out.println("overriding method");
		System.out.println("Tax is 30%");
	}

	public static void main(String[] args) {
		
		MethodOverRidingChild obj=new MethodOverRidingChild();
		obj.Rbi();
		/*
		 * why 30% has printed means because here the parent method has overridden
		 * and also obj created with the name of child.(lets check the below what happens if obj created with parent)
		 */
		MethodOverRidingParent obj1=new MethodOverRidingParent();
		obj1.Rbi();
		
		//now 10% has printed cause here we used parent class obj
		
	}

}
