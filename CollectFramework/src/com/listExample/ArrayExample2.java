package com.listExample;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ArrayExample2 {

	public static void main(String[] args) {
		//conversion of array to list
//		String arr[]= {"SRK","Akshay","John","Hrithik","siddharth"};		
//		List<String> actors=Arrays.asList(arr);
		
		ArrayList<String> actors =new ArrayList<String>();
		actors.add("SRK");
		actors.add("Akshay");
		actors.add("John");
		actors.add("Hrithik");
		actors.add("Sidaharth");
		actors.add("Varun");
		actors.add("Ranbir");
		actors.add("Allu Arjun");
		actors.add("Yash");
		actors.add("Raghav");
	
	
		System.out.println(actors);
		
		//let see different types of Iteration
		//using get method
//		for(int i=0;i<actors.size();i++) {
//			System.out.println(actors.get(i));
//		}
		
		
		//Using Iterator
//		Iterator<String> itr=actors.iterator();
//		while(itr.hasNext()) {
//			System.out.println(itr.next());
//			
//		}
		
		
		//Using ListIterator(only use for list)
//		ListIterator<String> litr=actors.listIterator(actors.size());
//		//ListIterator<String> litr=actors.listIterator(6);
//		while(litr.hasPrevious())//hasNext()
//		{
//			System.out.println(litr.previous());//litr.next()
//		}
		
		
		//Using for each loop
//		for(String act:actors)
//		{
//			System.out.println(act);
//		}
		
		
		actors.clear();
		
		ArrayList<String> movies=new ArrayList<String>();
		//System.out.println(movies.isEmpty());
		//System.out.println(actors.isEmpty());
		
		movies.add("Kantara");
        movies.add("Pushpa");
        movies.add("Jolly llb");
        movies.add("Demon Slayer");
        movies.add("Mahavatar Narshimha");
        movies.add("Pushpa");
        movies.add("KGF");
        movies.add("OMG");
        movies.add("DDLJ");
        movies.add("HSSH");
        movies.add("HAHK");
        movies.add("YJHD");
        movies.add("ZNMD");
        movies.add("KKKG");
        movies.add("AAA");
        
        
        //Collection Framework
        //Collection Interface
        //Collection Utility Class
        
        Collections.sort(movies);
       // Collections.reverse(movies);
        System.out.println(movies);
        Collections.shuffle(movies);
        System.out.println(movies);
        
        
        System.out.println(movies.contains("SKTKS"));
        
        
	}

}
