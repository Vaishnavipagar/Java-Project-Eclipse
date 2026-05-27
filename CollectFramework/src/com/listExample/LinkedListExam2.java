  package com.listExample;

import java.util.LinkedList;

public class LinkedListExam2 {

	public static void main(String[] args) {
		LinkedList<String> players=new LinkedList<String>();
		
		players.add("C.Ronaldo");
		players.add("L.Messi");
		players.add("V.Anand");
		players.add("P.V.Sindhu");
		players.add("S.Mandana");
		players.offer("M.Jordan");
		players.offer("S.Chettri");
		players.offer("B.Bhutia");
		players.offerFirst("M.kom");
		players.offerLast("A.Kumar");
		
		System.out.println(players);
		
		//Retrieves a data but does not remove it
		//DQueue
		System.out.println(players.element());
		System.out.println(players.peek());
		System.out.println(players.peekFirst());
		System.out.println(players.peekLast());
		System.out.println(players);
		
		
		//Retrieves the data and removes it from the list
		//list(arraylist madhe nhi ye)
		System.out.println(players.poll());
		System.out.println(players);
		System.out.println(players.pollFirst());
		System.out.println(players.pollLast());
		System.out.println(players);
		
		players.pop();
		System.out.println(players);
		players.push("K.Dev");
		System.out.println(players);
		
		}

}
