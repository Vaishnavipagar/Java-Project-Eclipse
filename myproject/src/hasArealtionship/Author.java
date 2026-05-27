package hasArealtionship;

public class Author {
	String name;
	String nationality;
	
	public Author(String name,String nationality) {
		this.name=name;
		this.nationality=nationality;
		
	}
	public void displayAuthor() {
		System.out.println("Author Name:"+name+" ,"+"Nationality:"+nationality);
	}

}
