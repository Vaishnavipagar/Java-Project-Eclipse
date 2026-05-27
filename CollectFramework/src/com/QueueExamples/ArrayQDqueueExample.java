package com.QueueExamples;

import java.util.ArrayDeque;

public class ArrayQDqueueExample {

	public static void main(String[] args) {
		ArrayDeque<String> cars=new ArrayDeque<String>();
		
		cars.add("Nano");
		cars.add("Thar");
		cars.offer("Harrier");
		cars.offer("Scorpio");
		//cars.offer(null);//NullPointerException
		cars.addFirst("Volvo-xc90");
		cars.offerFirst("BMW x7");
		cars.offer("Scorpio");
		cars.addLast("Audi 300ld");
		cars.offerLast("Fortuner");
		
		System.out.println(cars);
		System.out.println(cars.pop());
		System.out.println(cars.peek());
		System.out.println(cars.poll());
		System.out.println(cars);
		cars.push("Ferrari f1");
		System.out.println(cars);
		System.out.println(cars.pop());

	}

}
