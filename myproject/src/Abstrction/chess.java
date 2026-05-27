package Abstrction;
public class chess extends Sports{
	public void bestplayer(String name,int age) {
		System.out.println("THE BEST PLAYER IS:");
		System.out.println(name+" "+age);
		
	}
	public void bestorganisation(String board)
	{
		System.out.println("THE BEST BOARD IN WORLD IS:"+board);
	}
	public static void main(String[] args)
	{
		  Sports chess = new chess();
		  chess.bestplayer("Gukesh Dommaraju", 19);
		  chess.bestorganisation("WACA");
		  chess.display();
		  
	}

}



