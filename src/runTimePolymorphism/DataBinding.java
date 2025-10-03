package runTimePolymorphism;

public class DataBinding {

	public static void main(String[] args) {
		/*
		 * DataBinding:connecting to a method and calling the body of that particular method
		 * 
		 * there are two types of data bindings
		 * 
		 * 1)static data binding(early binding)--->when type of object is determined at compile time
		 *                                     --->method should be private,final,static
		 * 2)dynamic data binding(late binding)--->when type of object is determined at runtime                                   
		 */
    
		Browser obj=new Browser();
		obj.open();//compiler taken method from the browser class
		
		Browser obj1=new Chrome();
		obj1.open();//compile time lo referring browser class,runtime lo referring chrome class
	}

}
 