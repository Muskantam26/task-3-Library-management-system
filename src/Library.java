import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Library {

	private List<Book> books;
	private List<User> users;
	
	public Library() {
		
		books=new ArrayList<Book>();
		users = new ArrayList<User>();
	}
	
	public void addBook(Book book) {
		books.add(book);
	}
	
	public void registerUser(User user) {
		users.add(user);
	}
	
	public void showAllBooks() {
		System.out.println("Book in the Library");
		for(Book book : books) {
			System.out.println("-" +book);
		}
	}
	public Book findBook(String title) {
		for(Book book : books) {
			if (book.getTitle().equalsIgnoreCase(title)) {
				return book;
				
			}
		}
		return null;
	}
	
	public User findUser(String name) {
		for(User user : users) {
			if(user.getName().equalsIgnoreCase(name)) {
				return user;
			}
		}
		return null;
	}
	
	public void issueBook(String bookTitle, String userName) {
		Book book = findBook(bookTitle);
		User user = findUser(userName);
		
		if (book==null) {
			System.out.println("Book not found");
			
		}
		else if (user==null) {
			System.out.println("User not registerd");
			
		}
		else if (book.isIssued()) {
			System.out.println("Book is already issued");
			
		}
		else {
			user.borrowBook(book);
			System.out.println("Book issued to " +userName);
		}
	}
	
	public void returnBook(String bookTitle, String userName) {
		Book book = findBook(bookTitle);
		User user=findUser(userName);
		
		
		if (book==null || user==null) {
			System.out.println("Invalid book or user");
			return;
			
		}
		
		if (user.getBorrowedBooks().contains(book)) {
			user.returnBook(book);
			System.out.println("Book returned by " + userName);
			
		}
		else {
			System.out.println(userName + "did not borrow this book");
		}
	}

	
}
