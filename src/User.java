import java.util.ArrayList;
import java.util.List;

public class User {

	private String name;
	private List<Book> borrowedBooks;
	
//	public User(String name) {
//		
//		this.name=name;
//		borrowedBooks=new ArrayList<Book>();
//	}
	
	

	public User(String name) {
		// TODO Auto-generated constructor stub
		this.name=name;
		borrowedBooks=new ArrayList<Book>();
	}
	



	public String getName() {
		return name;
	}
	
	
	public void borrowBook(Book book) {
		borrowedBooks.add(book);
		book.issue();
	}
	
	public void returnBook(Book book) {
		borrowedBooks.remove(book);
		book.returnBook();
	}
	
	public List<Book> getBorrowedBooks(){
		return borrowedBooks;
	}
}
