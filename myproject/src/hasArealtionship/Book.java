package hasArealtionship;
//Book and Author
//Create:Class Author: name, nationality
//Class Book: title, price, Author author
//Demonstrate aggregation and create book objects with author info.
public class Book {
	String title;
	double price;
	Author author;
	
	public Book(String title,double price,Author author) {
		this.title=title;
		this.price=price;
		this.author=author;
		
	}
	
	public void displayBook() {
		System.out.println("Book title:"+title);
		System.out.println("price:"+price);
		author.displayAuthor();
		
	}

}
