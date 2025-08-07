import java.util.Scanner;

public class Main {

	
	public static void main(String[] args) {
		Library library = new Library();
		
		library.addBook(new Book("java basic", "james gosling"));
	library.addBook(new Book("Python Essentials", "Guido van Rossum"));
	library.addBook(new Book("C++ Primer", "Bjarne Stroustrup"));
	
	
	
	
	Scanner scanner = new Scanner(System.in);
	int choice;
	
	do {
		
		  System.out.println("\n--- Library Menu ---");
          System.out.println("1. Show all books");
          System.out.println("2. Register");
          System.out.println("3. Issue book");
          System.out.println("4. Return book");
         
          System.out.println("5. Exit");
          System.out.print("Enter choice: ");
          choice = scanner.nextInt();
          scanner.nextLine(); // consume newline


          switch (choice) {
          
          
          
              case 1:
                  library.showAllBooks();
                  break;
                  
              case 2:
                  System.out.print("Enter new user name: ");
                  String newUser = scanner.nextLine();
                  if (library.findUser(newUser) == null) {
                      library.registerUser(new User(newUser));
                      System.out.println("User '" + newUser + "' registered successfully.");
                  } else {
                      System.out.println("User already registered.");
                  }
                  break;
              case 3:
                  System.out.print("Enter user name: ");
                  String userNameIssue = scanner.nextLine();
                  System.out.print("Enter book title: ");
                  String bookTitleIssue = scanner.nextLine();
                  library.issueBook(bookTitleIssue, userNameIssue);
                  break;
              case 4:
                  System.out.print("Enter user name: ");
                  String userNameReturn = scanner.nextLine();
                  System.out.print("Enter book title: ");
                  String bookTitleReturn = scanner.nextLine();
                  library.returnBook(bookTitleReturn, userNameReturn);
                  break;
                 case 5:
                  System.out.println("Exiting system. Goodbye!");
                  
                  break;
              default:
                  System.out.println("Invalid option. Try again.");
          
          }
          
	} while (choice != 5);
	scanner.close();
	}
	
}
