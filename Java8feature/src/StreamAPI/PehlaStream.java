package StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class PehlaStream {
	public static void main(String args[]) {
		
//	     Integer arr[] = {52,7,78,95,11,2,99,23,12,62};             //One Way
//		List<Integer> numbers = Arrays.asList(arr);    //arr se list me convert krna h to asList
		
		List<Integer> numbers = Arrays.asList(52,7,78,95,11,2,99,23,12,62);  //Second Way
		
		List<Integer> even = numbers.stream()    //starting/creating a stream
				.filter(n->n%2 == 0)            //used to filter a stream(logic k part)
				.map(n->n * n)                  //used to modify the stream
//				 .sorted()                       //ascending sort order
				.sorted((a,b)->b - a)           //sorting in descending order
				.collect(Collectors.toList());  //used to collect all as a List
		
		System.out.println(even);
		
		
//		List<Integer> odd = numbers.stream()
//				.filter(n->n%2 != 0)
//				.collect(Collectors.toList());
//		
//		System.out.println(odd);
		
		
		List<String> names = Arrays.asList("Aishwarya","Vaishnavi","Sonal","Prerna","Gargi","Mayu","Dhanshree","Gayatri","Aditi","Apurva","Aishwarya","Vaishnavi","Sonal");
		
//		List<String> naam = names.stream()
//				.filter(s->s.startsWith("A"))      //starts with A
////				.filter(s->!s.startsWith("A"))      //Not starts with A
//				.map(s->s.toUpperCase())
//				.sorted()
//				.collect(Collectors.toList());
//		
//		System.out.println(naam);
		
		Set<String> naam = names.stream()
//				.filter(s->s.startsWith("A"))
				.filter(s->!s.startsWith("A"))
				.map(s->s.toUpperCase())
               .collect(Collectors.toSet());
		
		System.out.println(naam);
		System.out.println(names);
	} 
}



