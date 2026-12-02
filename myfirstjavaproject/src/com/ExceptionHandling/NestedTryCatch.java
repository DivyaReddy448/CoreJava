package com.ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class NestedTryCatch {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		try {
			System.out.println("enter a number1");
			int num1=sc.nextInt();
			int res1=num1/10;
			System.out.println(res1);
			try {
				System.out.println("enter a number");
				int num2=sc.nextInt();
				int res2=num2/100;
				System.out.println(res2);
				try {
					System.out.println("enter a string:");
					String name=sc.next();
					System.out.println(name);
				}catch(InputMismatchException m) {
					System.err.println(m.getMessage());
				}finally {
					System.out.println("finally -3");
					int res3=res2/0;
				}
			}catch(Exception e2) {
				System.out.println("catch 2");
				System.err.println(e2.getMessage());
			}finally {
				System.out.println("finally-2");
			}
		}catch(Exception e1) {
			System.err.println(e1.getMessage());
		}finally {
			System.out.println("finally-1");
			sc.close();
		}

	}

}
