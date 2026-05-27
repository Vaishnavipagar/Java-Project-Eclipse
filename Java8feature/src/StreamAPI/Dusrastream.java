package StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Dusrastream {

	public static void main(String[] args) {
		List<Integer> numbers=
				Arrays.asList(98,96,45,12,11,58,7,1,29,71);
		
//		int sum=0;
//		for(Integer n: numbers)
//		{
//			sum=sum+n;
//		}
//		System.out.println(sum);
		
//		int total=numbers.stream().reduce(0, (sum,n)->sum+n);//zero is initial value
//		System.out.println(total);

//		int prod=numbers.stream().reduce(1, (p,n)->p*n);
//		System.out.println(prod);
		
//		int total=numbers.stream().collect(Collectors.summingInt(n->n));
//		System.out.println(total);
		
//		double avg=numbers.stream().collect(Collectors.averagingInt(n->n));
//		System.out.println(avg);
		
		
//		int max_num=numbers.stream().max((a,b)->a>b?1:-1).get();//a>b replace to a-b is also run
//		System.out.println(max_num);
		
//		int min_num=numbers.stream().min((a,b)->a>b?1:-1).get();//a>b replace to a-b is also run
//		System.out.println(min_num)

		
		
//		Stream.iterate(1,n->n+1).limit(10).forEach(System.out::println);// one to ten number print
		
//	    Stream.iterate(2,n->n+2).limit(10).forEach(System.out::println);//even numbers
		
//		Stream.iterate(1,n->n+2).limit(10).forEach(System.out::println);//odd number
		
//		Stream.iterate(1,n->n+1).map(n->n*4).limit(10).forEach(System.out::println);//four table
//		Stream.iterate(1,n->n+1).map(n->n*7).limit(10).forEach(System.out::println);//seven table
		
		
		//anonymouns array
//		int arr[]= {11,22,33,44,55,66};
		
//		int arr1[]=new int[] {55,66,77,88,99};
//		System.out.println(arr1[3]);
		
//		int arr3[];arr3=new int[] {23,43,45,64};
//		System.out.println(arr3[3]);
		
		
		//fibbonacci series using stream
	    //0 1 1 2 3 5 8 13 21 34 ...........
		Stream.iterate(new int[] {0,1},fib->new int[] {fib[1],fib[0]+fib[1]})//a=b,b=sum
		.limit(10).map(fib->fib[0]).forEach(System.out::println);
		
		
		
	}
}
