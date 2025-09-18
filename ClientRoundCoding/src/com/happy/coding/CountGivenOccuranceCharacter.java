package com.happy.coding;

public class CountGivenOccuranceCharacter {

	public static void main(String[] args) {
		String str = "Java programming language";
		char targetChar = 'a';
		long count = str.chars().filter(ch -> ch == targetChar).count();
		System.out.println(count);
	}

}
