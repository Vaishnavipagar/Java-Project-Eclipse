package com.listExample;

import java.util.LinkedList;

public class LinkedlistExam1 {

	public static void main(String[] args) {
		LinkedList<String> places=new LinkedList<String>();
		places.add("Kashmir");
		places.add(null);
		places.add("Udaipur");
		places.add("Bali");
		places.add("Ladakh");
		places.addFirst("Manali");
		places.addLast("Sweden");
		
		System.out.println(places);
		
		places.offer("Switzerland");
		places.offer("Kathmandu");
		places.offer("Paro");
		places.offer(null);
		places.offerFirst("Spain");
		places.offerLast("Romania");
		places.offer("Kathmandu");
		places.offer("Paro");
		
		System.out.println(places);

	}

}
