package com.happy.logicalcoding;

public class ReverseString {

	public static void main(String[] args) {
		String inputString = "SharwanKumar";
		String reverse ="";
		for(int i = inputString.length() - 1; i >= 0; i--) {
			reverse=reverse + inputString.charAt(i);
		}
		System.out.println(reverse);
	}

}
