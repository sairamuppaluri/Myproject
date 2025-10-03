package com.amazon.giftcards;

public class Arithmatic_Operations_Parent {

	
		 
		public int addition(int a,int b) {
			System.out.println("this is addition method");
			int addition;
			addition=a+b;
			return addition;
		}
		
		public String toUppercase(String name) {
			System.out.println("changing name to UpperCase");
			String uppercaseName=name.toUpperCase();
			return uppercaseName;
		}
		
		public String toLowerCase(String name) {
			System.out.println("changing name to LowerCase");
			String lowercaseName=name.toLowerCase();
			return lowercaseName;
		}

	}

