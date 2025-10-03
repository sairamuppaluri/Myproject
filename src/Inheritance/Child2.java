package Inheritance;//MultiLevel Inheritance

public class Child2 extends Child1 {
	
	int x=10;
	 public void tables() {
		 System.out.println("this is Child2 class method:tables method()");
	 }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Child2 obj1 =new Child2();
		obj1.total();//Accessing the child1 class
		obj1.tables();//Accessing the child1 class
		System.out.println(obj1.addition(35, 35));//accessing parent1 class
		

	}

}
