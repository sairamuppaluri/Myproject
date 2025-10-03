package Java_Basic_programs;

public class String_Reverse_using_StringBuffer {

	public static void main(String[] args) {
		
		String name = "Automation testing is easy";
		
		StringBuffer sbf = new StringBuffer(name);
		
		sbf.reverse();
		
		System.out.println(sbf);


	}

}
