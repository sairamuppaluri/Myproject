package exception.handling;

public class ExceptionHandling {

	public static void main(String[] args) {
		
		String charValue=("java");
	    char[] charArray = charValue.toCharArray();
		System.out.println(charArray[0]);
		System.out.println(charArray[1]);
		System.out.println(charArray[2]);
		System.out.println(charArray[3]);
		
		try {
		System.out.println(charArray[4]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
		}
		
		
		try {
		   int a;
		   a=2/0;
		}
		catch(ArithmeticException e) {
			System.out.println(e);
		}
	}

}
