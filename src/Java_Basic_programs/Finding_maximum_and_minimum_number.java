package Java_Basic_programs;

public class Finding_maximum_and_minimum_number {
	
	public static void main(String[] args) {
	
	int a[] = {23,17,89,44,34,98,43};
	
	//to print maximum value in an array
	
	 int max=a[0];//here a[0] will consider the first number of an array,because index starts with 0
	 
    for(int i=1;i<a.length;i++) {
    	
    	if(a[i]>max) {
    		
    		max=a[i];
    		
    	}
    	
    	
    }
     
    System.out.println("printing max value:"+ max);
    
    int min=a[0];
    
    for(int i=1;i<a.length;i++) {
    	
    	if(a[i]<min) {
    		min = a[i];
    		
    	}
    	
    }
    
    System.out.println("printing the minimum value: "+ min);
 }

}
