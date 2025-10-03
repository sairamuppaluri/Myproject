package com.amazon.giftcards;

public class Control_DecisionStatements{

	private static final int case1 = 0;

	public static void main(String[] args) {
		/*
		 * control statements: the  control statements are used to control the flow of the  java code
		 * 3 types of control statements
		 * 1.Decision statements:if,switch
		 * 2.Loop statements:for,while,do while,for each
		 * 3.Jump statements:break,continue
		 */
		
		/*
		 * Decision statement
		 *  
		 *A) 1)simple if :
		 *         syntax:if(condition){
		 *            statement/block of code
		 *            }
		 * 
		 */
		//example of if Statement
		System.out.println("********if statement*****");
		
		 String expectedValue = "Amazon.co.in";
		 String actualValue = "amazon.co.in";
		 
		 if(expectedValue.equalsIgnoreCase(actualValue)){
		    System.out.println("yes both are same");
		 }
		
		 
		 // 2)example of if else statement
		 
		 System.out.println("********if else statement*****");
		 int a=0;
		 if(a==1){
			 System.out.println("True");
		 }
		 else{
		     System.out.println("False");
		 }
		
		 //3)example of if else if ladder
		 
		 int scienceMarks=86;
		 int socialMarks=65;
		 if(scienceMarks==100) {
			 System.out.println("very good");
		 }
			 else if(socialMarks==100) {
				 System.out.println("very good");
			 }
			 else{
				 System.out.println("good");
			 }
			 

		 
	 
	
	
	      
            
           /*
            * 4)Nested if statement: if the simple if statement contains "if or if-else statements" inside it is known as nested if statement
            * syntax:if(condition 1){
            *                    true block statement;
            *                      if(condition 2){
            *                           true block;
            *                           }
            *                     else{
            *                     false block;
            *                         }
            *                         }     
            *                    
            */

             //example of nested if
		 
		 System.out.println("**********Nested if**********");
		 
		 int teluguMarks=100;
		 int englishMarks=87;
		 
		 //scenario: whoever got 100 tell them that you are good or else prepare well
		 
 if(teluguMarks==100) {
			 if(englishMarks==98) {
				 System.out.println("you are good");
			 }
			 else {
				 System.out.println("prepare well");
			 }
		 }
	
	// both the if stmnts (1 and 2)need to be "true" or else, else statement will be printed
 
 
 /*
  * B)switch statement
  * 
  * SYNTAX:switch(expression){
  *                case value1:
  *                 block of code;
  *                case value2:
  *                block of code;
  *                case value3:
  *                block of code;
  *                default:
  *                  default statement;
  * 
  */
	// example of switch statement
	System.out.println("********switch case*********");
	int dayNumber=1;
	   switch(dayNumber) {
	   case 1:
		   System.out.println("its Monday");
	   case 2:
		   System.out.println("its tuesday");
		   break;
	   case 3:
		   System.out.println("its wednesday");
	   case 4:
		   System.out.println("its thursday");
	   case 5:
		   System.out.println("its friday");
	   case 6:
		   System.out.println("its saturday");
	   case 7:
		   System.out.println("its sunday");
	   default:
		   System.out.println("you have give the invalid number");
	   
	   
	   }
	
	 
	
	
	} 
}
	
	


	      
  