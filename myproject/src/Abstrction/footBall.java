package Abstrction;
public class footBall  extends Sports{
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
		 Sports foot = new footBall();
		  foot.bestplayer("Lionel Messi", 37);
		  foot.bestorganisation("FIFA");
		  foot.display();
		  
	}
	


}
