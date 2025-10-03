package Inheritance;

public class HierarchialParent {
	
	public int addition1(int a,int b) {
		System.out.println("this is addition method");
		int addition;
		addition=a+b;
		return addition;
	}
	
	public String touppercase1(String name) {
		System.out.println("changing name to UpperCase");
		String uppercaseName=name.toUpperCase();
		return uppercaseName;
	}
	
	public String toLowerCase1(String name) {
		System.out.println("changing name to LowerCase");
		String lowercaseName=name.toLowerCase();
		return lowercaseName;
	}

}
