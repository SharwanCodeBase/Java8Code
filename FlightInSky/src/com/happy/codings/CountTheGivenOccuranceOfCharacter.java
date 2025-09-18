package com.happy.codings;

public class CountTheGivenOccuranceOfCharacter {

	public static void main(String[] args) {
		String str = "java is a programming language";
		char targetElement = 'a';
		long count = str.chars().filter(ch ->ch==targetElement).count();
		System.out.println(targetElement +" count is = "+count);
	}

}
