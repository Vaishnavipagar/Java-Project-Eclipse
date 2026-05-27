package Abstrction;
public class BasketBall extends Sports {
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
		Sports basket = new BasketBall();
		basket.bestplayer("Michael jordan", 62);
		basket.bestorganisation("NBA");
		basket.display();
	}

}



