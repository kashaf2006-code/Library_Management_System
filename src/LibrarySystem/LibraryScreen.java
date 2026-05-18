package LibrarySystem;
	import java.time.LocalDate;
import java.util.Scanner;

public class LibraryScreen {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        //object of library Functionality 
	        LibraryFuntionality library = new LibraryFuntionality();

	        while (true) {
	            System.out.println("===== Library System =====");
	            System.out.println("1. Student");
	            System.out.println("2. Librarian");
	            System.out.println("3. Exit");
	            System.out.print("Choose your role: ");
	            int role = sc.nextInt();
	            sc.nextLine(); // consume newline
	            System.out.println("--------------------------------------");

	            switch (role) {
	                case 1: // Student
	                    studentMenu(sc, library);
	                    break;
	                case 2: // Librarian
	                    librarianMenu(sc, library);
	                    break;
	                case 3:
	                    System.out.println("Exiting system. Goodbye!");
	                    sc.close();
	                    return;
	                default:
	                    System.out.println("Invalid option. Try again.");
	            }
	        }
	    }

	    // ----- Helper methods for input -----
	    static Book inputAllBookData(Scanner sc) {
	        System.out.print("Enter Book ID: ");
	        int id = sc.nextInt();
	        sc.nextLine(); // consume newline
	        System.out.print("Enter Book Name: ");
	        String name = sc.nextLine();
	        System.out.print("Enter Author Name: ");
	        String author = sc.nextLine();
	        System.out.print("Enter Book Price: ");
	        int  price = sc.nextInt();
	        sc.nextLine(); // consume newline
	        return new Book(id, name, author, price);
	    }

	    static String inputBookName(Scanner sc) {
	        System.out.print("Enter Book Name: ");
	        return sc.nextLine();
	    }

	    static int inputBookId(Scanner sc) {
	        System.out.print("Enter Book ID: ");
	        int id = sc.nextInt();
	        sc.nextLine(); // consume newline
	        return id;
	    }

	    // ----- Student menu -----
	    static void studentMenu(Scanner sc, LibraryFuntionality library) {
	        while (true) {
	            System.out.println("\n--- Student Menu ---");
	            System.out.println("1. Borrow Book");
	            System.out.println("2. Return Book");
	            System.out.println("3. Search Book");
	            System.out.println("4. Display All Books");
	            System.out.println("5. Back");
	            System.out.print("Choose option: ");
	            int choice = sc.nextInt();
	            sc.nextLine();

	            switch (choice) {
	                case 1:
	                    int borrowId = inputBookId(sc);
	                    System.out.print("Enter your name: ");
	                    String client = sc.nextLine();
	                    library.borrowBook(borrowId, client);
	                    break;
	                case 2:
	                    int returnId = inputBookId(sc);
	                    System.out.print("Enter your name: ");
	                    String clientReturn = sc.nextLine();
	                    System.out.print("Enter return date (yyyy-mm-dd): ");
	                    String returnDateInput = sc.nextLine();
	                    LocalDate returnDate = LocalDate.parse(returnDateInput);
	                    library.returnBook(returnId, clientReturn,returnDate);
	                    break;
	                case 3:
	                    int searchId = inputBookId(sc);
	                    String searchName = inputBookName(sc);
	                    library.searchBook(searchId, searchName);
	                    break;
	                case 4:
	                    library.displayAllBooks();
	                    break;
	                case 5:
	                    return;
	                default:
	                    System.out.println("Invalid option.");
	            }
	        }
	    }

	    // ----- Librarian menu -----
	    static void librarianMenu(Scanner sc, LibraryFuntionality library) {
	        while (true) {
	            System.out.println("\n--- Librarian Menu ---");
	            System.out.println("1. Add Book");
	            System.out.println("2. Delete Book");
	            System.out.println("3. Search Book");
	            System.out.println("4. Display All Books");
	            System.out.println("5. Total Income");
	            System.out.println("6. Undo Last Action");
	            System.out.println("7. Back");
	            System.out.print("Choose option: ");
	            int choice = sc.nextInt();
	            sc.nextLine();

	            switch (choice) {
	                case 1:
	                    Book newBook = inputAllBookData(sc);
	                    library.addBook(newBook, false);
	                    break;
	                case 2:
	                    int delId = inputBookId(sc);
	                    String delName = inputBookName(sc);
	                    library.delBook(delName, delId, false);
	                    break;
	                case 3:
	                    int searchId = inputBookId(sc);
	                    String searchName = inputBookName(sc);
	                    library.searchBook(searchId, searchName);
	                    break;
	                case 4:
	                    library.displayAllBooks();
	                    break;
	                case 5:
	                    System.out.println("Total Income: " + library.TotalIncome);
	                    break;
	                case 6:
	                    library.undoActioN();
	                    break;
	                case 7:
	                    return;
	                default:
	                    System.out.println("Invalid option.");
	            }
	        }
	    }
	}


