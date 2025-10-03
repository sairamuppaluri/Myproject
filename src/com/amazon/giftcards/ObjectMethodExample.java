package com.amazon.giftcards;

public class ObjectMethodExample {

	
	int a=10;
	int b=20;
	
	public  int addition(int a,int b)
	{
		int c;
		c =a+b;
		return c;
	}
	public static void main(String[] args) {
		// object: An entity which has both state and behavior is known as object
		//creating an object
		
		//System.out.println(a);
		ObjectMethodExample object1 = new ObjectMethodExample();	
		
		
		/*
		 * ObjectMethodExample=ClassName
		 * object1=object name
		 * new=new keyword
		 * ObjectMethodExample()=constructor
		 * 
		 */
		System.out.println(object1.a);//call the variable
		
		int c=10;
		System.out.println("sairam");
		
		System.out.println(c);
		
		
		
		/*
		 * Method: method is used to perform the task
		 * 
		 *  creating a method/declaring method
		 *  
		 *  "Access Modifier","return type","method name"()(parameter list)--->call it as Method Header
		 *  
		 *  {
		 *      //METHOD BODY
		 *      
		 *  }
		 *  
		 * Access Modifier: Public,private,protected,default
		 * 
		 * return type: int,char,float,boolean,double,array,collections
		 *             --->void= in this return type method you wont get anything  in return,
		 *
		 * method name():can be anything  ex:addition(),login functionality()
		 * 
		 * parameter list():in this parameter list there should be one data type and variable name
		 *                    ex:(int index),(char a).
		 * 
		 */
		
		
		//how to call the user defined method
		
		System.out.println("********calling the user defined method************");
		
		System.out.println(object1.addition(c, c));
		
		System.out.println(object1.addition(10, 10));
                          		
		  

	}

}
