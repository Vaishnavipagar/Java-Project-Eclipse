package inheritancesexample;

public class BMW  extends CarDetails{
	String color="Sky Blue";
	
public static void main(String[] args) {
		BMW bm=new BMW();
		bm.khareedlo();
		System.out.println("chosen color:"+bm.color);
		bm.display();
	
		
	}

}
