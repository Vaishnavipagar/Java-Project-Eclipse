package OOP;
//bus(),train(),flight(),cab()
import java.util.Scanner;
public class Travelmode {
	public  void bus(){
		System.out.println("I am traveling through bus");
	}
	public void train() {
		System.out.println("I am traveling through  train");
	}
	public  void flight() {
		System.out.println("I am traveling through flight");
		
	}
	public void cab() {
		System.out.println("I am traveling through cab");
	}
		
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the mode of travel:");
		String mode=sc.nextLine();
		Travelmode tm=new Travelmode();
		if(mode.equalsIgnoreCase("cab"))
		{
			tm.cab();
		}
		else if(mode.equalsIgnoreCase("bus")) {
			tm.bus();
			
		}
		else if(mode.equalsIgnoreCase("flight")) {
			tm.flight();
		}
		else if(mode.equalsIgnoreCase("train")) {
			tm.train();
		}
		else {
            System.out.println("Invalid mode of travel");
        }
		
	}
		
}
	
	
	