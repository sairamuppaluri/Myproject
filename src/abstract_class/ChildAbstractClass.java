package abstract_class;

public class ChildAbstractClass extends ExampleAbstractClass {

	public static void main(String[] args) {
		
		ChildAbstractClass obj=new ChildAbstractClass();
		obj.name();//
		obj.name2();
		

	}

	@Override
	void name() {
		System.out.println("implemented here the child class");
		
	}

}
