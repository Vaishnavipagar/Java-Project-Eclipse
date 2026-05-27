package pratice2;

public class TrafficSignal {

	public static void main(String[] args) {
		String signal="YELLOW";
		switch(signal)
		{
		case "GREEN":
			System.out.println("BHAGOO");
			break;
			
		case "YELLOW":
			System.out.println("RUKO JARA SABAR KARO");
			break;
			
		case "RED":
			System.out.println("RUKNA MAT YAHA");
			break;
			
		default:
			System.out.println("KHATAM TATA BY BY");
		}

	}

}
