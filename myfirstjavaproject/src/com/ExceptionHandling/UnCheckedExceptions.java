package com.ExceptionHandling;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

//Write a Java Program to Handle the un-checked Exceptions in a single class
//1.ArithmeticException
//2.NullPointerException
//3.ArrayIndexOutOfBoundsException
//4.StringIndexOutOfBoundsException
//5.InputMismatchException
//6.ClassCastException
public class UnCheckedExceptions {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			int a = 10 / 0;
		} catch (ArithmeticException ae) {
			System.err.println(ae.getMessage());
		}
		try {
			String b = null;
			System.out.println(b.length());

		} catch (NullPointerException ne) {
			ne.printStackTrace();
		}
		try {
			int[] a = new int[3];
			a[0] = 10;
			a[1] = 10;
			a[2] = 10;
			a[3] = 10;
			System.out.println(Arrays.toString(a));
		} catch (ArrayIndexOutOfBoundsException ie) {
			System.err.println(ie.toString());
		}
		try {
			String a1 = "roses are red";
			System.out.println("character at: " + a1.charAt(6));
			System.out.println(a1.charAt(30));
		} catch (StringIndexOutOfBoundsException se) {
			System.err.println(se.getMessage());
		}
		try {
			System.out.println("enter a number:");
			int a = sc.nextInt();
			System.out.println(a);
		} catch (InputMismatchException ie) {
			System.err.println(ie.toString());
		}
		//ClassCastException
		try {
			class A{
				void method() {
					System.out.println("method ");
				}
			
			}
			class B extends A{
				@Override
				void method() {
					System.out.println("method 1");
				}
				
			}
			A a1 = new A();
			a1.method();
			B b = new B();
			b.method();
			
			A c=new B();
			c.method();
			B d = (B) new A();
			d.method();
			
			}catch(ClassCastException ce) {
				System.err.println(ce.getMessage());
			}
		


		finally {
			System.out.println("finally block");
			sc.close();
		}

	}

}
