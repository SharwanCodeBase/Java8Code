package com.happy.coding;

import java.util.Arrays;
import java.util.List;

public class Print2ndAnd3rdElement {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10, 20, 30, 40, 50); 
		/* list.stream().skip(1).limit(2).forEach(System.out::println); */
		if(list.size()>=2) {
			System.out.println(list.get(1)); 
			System.out.println(list.get(2)); 
		}
	}

}
