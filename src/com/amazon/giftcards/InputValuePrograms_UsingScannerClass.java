package com.amazon.giftcards;

import java.util.Scanner;

public class InputValuePrograms_UsingScannerClass {

	public static void main(String[] args) {

      int empid = 2115806;
      int a=05, b = 06;
      int add = a+b;
      
      System.out.println(empid);
      System.out.println(add);
      
      // now we are importing scanner class to input the values in console to print, we are calling the scanner class by craeting an object to it
      
     
      Scanner in =new Scanner(System.in);//
      int Id = 2115806;
      System.out.println("Enter you EmpID:");
      int id =in.nextInt();// we have to use the .nextInt() method to print integer in console 
      System.out.println("Enter you Name:");
      String Name=in.next();// we have to use the .next() method to print String in console
      System.out.println("Enter you Percentage:");
      double percentage=in.nextDouble();// we have to use the .nextdouble() method to print double datatype in console
      System.out.println("Enter you salary:");
      float salary=in.nextFloat();
     
   
      
      
      
      System.out.println("******************************************");
      System.out.println("Here are the details");
      System.out.println("Id:"+id);
      System.out.println("Name:"+Name);
      System.out.println("percentage:"+percentage);
      System.out.println("salary:"+salary);
      
	}

}
