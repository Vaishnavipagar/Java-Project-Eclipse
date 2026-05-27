package Abstrction;
public class Cricket extends Sports {
	public void bestplayer(String name,int age) {
		System.out.println("THE BEST PLAYER IS:");
		System.out.println(name+" "+age);
		
	}
	public void bestorganisation(String board)
	{
		System.out.println("THE BEST BOARD IN WORLD IS:"+board);
	}

	public static void main(String[] args) {
		 Sports cric = new Cricket();
		cric.bestplayer("M S DHONI", 44);
		cric.bestorganisation("BCCI");
		cric.display();
		

	}

}



