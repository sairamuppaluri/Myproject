package Polymorphism;

public class MethodOverLoading {
	
	/*
	 * method overloading--->it means when we create method with the same method name
	 * but different parameters is known as method overloading
	 */
	
	public int addition(int a,int b) {
		System.out.println("this is method overloading");
		int c;
		c=a+b;
		return c;
	}
	
	public int addition(int a,int b,int c) {
		int d;
		d=a+b+c;
		return d;
	}
	
	public int addition(int a,int b, int c, int d) {
		int e;
		e=a+b+c+d;
		return e;
	}
	
	public double addition(int a,double b) {
		double c;
		c=a+b;
		return c;
	}

	public static void main(String[] args) {
		
		MethodOverLoading obj=new MethodOverLoading();
		
		System.out.println(obj.addition(25,25));
		System.out.println(obj.addition(25, 25, 50));
		System.out.println(obj.addition(20, 40, 30, 50));
		System.out.println(obj.addition(30, 50.90));

	}

}
