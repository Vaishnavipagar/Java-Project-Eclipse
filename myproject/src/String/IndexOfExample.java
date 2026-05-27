package String;

public class IndexOfExample {

	public static void main(String[] args) {
		//indexOf()---This method is used to find the index of a character
		//if the character does not exists it returns -1
		
		String str="cyber";//banana
		int i=str.indexOf('b');//a--1 index print
		//int i=str.indexOf('a',2);
		System.out.println(i);
		
		
		//lastIndexOf()---it is used to find the index of a character 
		//from the end if the character does not exists it return -1 
		
		String a="vaishnavi";
		int b=a.lastIndexOf('a');
		System.out.println(b);

	}

}
