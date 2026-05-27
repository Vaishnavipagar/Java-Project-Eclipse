package String;
import java.util.Scanner;
public class TreasureHunt {
	public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter directions in uppercase: ");
      String s = sc.nextLine();
      int x = 0; 
      int y = 0; 
        for (int i = 0; i <s.length(); i++) {
            char ch = s.charAt(i);
            switch (ch) {
               case 'N':
                  y++;
                   break;
               case 'S':
                    y--;
                    break;
                case 'E':
                    x++;
                    break;
                case 'W':
                    x--;
                    break;
                default:
                   break;
            }
        }
System.out.println(y+ " " + x);
    }
}
      
     
	


