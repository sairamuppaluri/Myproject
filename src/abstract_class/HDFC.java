package abstract_class;

public class HDFC extends RBI {

	public static void main(String[] args) {
		
		HDFC obj=new HDFC();
		obj.Gst();
		obj.Tax();
		obj.banks();
		
		System.out.println("******************************");
		
		RBI obj1=new HDFC();
		obj1.Gst();//runtime polymorphism:Actually this GST method is in parent of RBI class but it is giving the value of child ie.,, runtime polymrphsm
		obj1.Tax();
		
		
		

	}

	@Override
	void Gst() {
		System.out.println("HDFC GST presenting here");//doing implementation here in child class for abstract class 
		
	}

	@Override
	void Tax() {
		System.out.println("HDFC Tax is presenting here");//doing implementation here in child class for abstract class
		
	}

}
