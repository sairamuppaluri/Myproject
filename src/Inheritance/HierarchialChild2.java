package Inheritance;

public class HierarchialChild2 extends HierarchialParent {
	
	public void example() {
		System.out.println("I love my INDIA");
	}

	public static void main(String[] args) {
		
		HierarchialChild2 obj =new HierarchialChild2();
		
		System.out.println(obj.toLowerCase1("INDIA"));

	}

}
