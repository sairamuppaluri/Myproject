package InterfaceExample;

public class Example implements RBI_India,RBI_UK  {

	public static void main(String[] args) {
		
		Hdfc obj=new Hdfc();//creating an object for interface, to hide everything we need to give class name as parent(RBI) and constructor as child()Hdfc 
		obj.GST();
		obj.tax(); 
		
		Example obj1=new Example();//creating an object for multiple interface class we have to use class name
		
		obj1.id();
		obj1.rollno();
		obj1.id_India();
		obj1.id_India();
		obj1.name();
		

	}

	@Override
	public void id() {
		System.out.println("id from uk");
		
	}

	@Override
	public void rollno() {
		System.out.println("rollno from uk");
		
	}

	@Override
	public void id_India() {
		System.out.println("id from India");
		
	}

	@Override
	public void rollno_India() {
		System.out.println("rollno from India");
		
	}

	@Override
	public void name() {
		System.out.println("both the methods are in single it avoid duplicate");
		
	}

}
