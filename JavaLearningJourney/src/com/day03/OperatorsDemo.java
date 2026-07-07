package com.day03;

/**
 * Demonstrates different types of operators in Java.
 *
 * Author : Shahbaj Alam Module : Day 03 - Operators
 */

public class OperatorsDemo {

	public static void main(String[] args) {

		int a = 20;
		int b = 10;

		// Arithmetic Operators
		System.out.println("===== Arithmetic Operators =====");
		System.out.println("Addition       : " + (a + b));
		System.out.println("Subtraction    : " + (a - b));
		System.out.println("Multiplication : " + (a * b));
		System.out.println("Division       : " + (a / b));
		System.out.println("Modulus        : " + (a % b));

		// Relational Operators
		System.out.println("\n===== Relational Operators =====");
		System.out.println("a > b  : " + (a > b));
		System.out.println("a < b  : " + (a < b));
		System.out.println("a == b : " + (a == b));
		System.out.println("a != b : " + (a != b));
		System.out.println("a >= b : " + (a >= b));
		System.out.println("a <= b : " + (a <= b));

		// Logical Operators
		boolean x = true;
		boolean y = false;

		System.out.println("\n===== Logical Operators =====");
		System.out.println("x && y : " + (x && y));
		System.out.println("x || y : " + (x || y));
		System.out.println("!x     : " + (!x));

		// Assignment Operators
		int number = 5;

		System.out.println("\n===== Assignment Operators =====");
		number += 5;
		System.out.println("After += : " + number);

		number -= 2;
		System.out.println("After -= : " + number);

		number *= 3;
		System.out.println("After *= : " + number);

		number /= 2;
		System.out.println("After /= : " + number);

		number %= 4;
		System.out.println("After %= : " + number);

		// Unary Operators
		int value = 10;

		System.out.println("\n===== Unary Operators =====");
		System.out.println("Original Value : " + value);
		System.out.println("Pre Increment  : " + (++value));
		System.out.println("Post Increment : " + (value++));
		System.out.println("Current Value  : " + value);
		System.out.println("Pre Decrement  : " + (--value));
		System.out.println("Post Decrement : " + (value--));
		System.out.println("Final Value    : " + value);
	}
}