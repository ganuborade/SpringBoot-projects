package com.training.app;

import java.util.Scanner;

public class Exam {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		
		
		Character s = str.chars().mapToObj(c->(char)c)
			.filter(ch->str.indexOf(ch)!=str.lastIndexOf(ch))
			.distinct().skip(3)
			.findFirst().orElse(null);
		
		System.out.println(s);
				
		
		
		
//		Map<String, Long> collect = Arrays.stream(str.split(""))
//			.collect(Collectors.groupingBy(
//					Function.identity(),Collectors.counting()));
//		
//		for(Entry<String, Long> data:collect.entrySet())
//		{
//			System.out.println(data.getKey()+"  "+data.getValue());
//		}
	}
}
