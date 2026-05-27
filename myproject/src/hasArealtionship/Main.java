package hasArealtionship;

public class Main {
	public static void main(String[] args) {
		 Author a1 = new Author("J.K. Rowling", "British");
	     Author a2 = new Author("George R.R. Martin", "American");
	     Author a3 = new Author("Dan Brown", "American");
	     Author a4 = new Author("Chetan Bhagat", "Indian");
	     Author a5 = new Author("Haruki Murakami", "Japanese");
	        
	     Book b1 = new Book("Harry Potter and the Sorcerer's Stone", 29.99, a1);
	     Book b2 = new Book("Game of Thrones", 39.99, a2);
	     Book b3 = new Book("The Da Vinci Code", 25.99, a3);
	     Book b4 = new Book("2 States", 15.50, a4);
	     Book b5 = new Book("Kafka on the Shore", 22.75, a5);
	     
	     b1.displayBook();
	     b2.displayBook();
	     b3.displayBook();
	     b4.displayBook();
	     b5.displayBook();
	}

}
