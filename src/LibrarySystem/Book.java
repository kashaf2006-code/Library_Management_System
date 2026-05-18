package LibrarySystem;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.Queue;
// this is the class that store every book as a node using linked list concept
public class Book {
	private  int id;//the id of book
	private String author;//name of author
	private String b_name;//book name
	private int b_price;//book price
	private boolean isborrowed=false;//to check if bookis borrow
	private LocalDate issuedate;//to generate a issue date
    private Queue<String> borrowQueue;  // users waiting for this book
    Book next;
    
    //constructor
    public Book(int id, String b_name, String author, int b_price) {
        this.id = id;
        this.b_name = b_name;
        this.author = author;
        this.b_price = b_price;
        this.isborrowed = false;
        this.issuedate = null;
        this.borrowQueue = new LinkedList<>();
        this.next = null;
    }
	

    // --- Getters and Setters ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getB_name() {
        return b_name;
    }

    public Queue<String> getBorrowQueue() {
        return borrowQueue;
    }
    public void setBorrowQueue(Queue<String> borrowQueue) {
        this.borrowQueue = borrowQueue;
    }
    public void setB_name(String b_name) {
        this.b_name = b_name;
    }

    public int getB_price() {
        return b_price;
    }

    public void setB_price(int b_price) {
        this.b_price = b_price;
    }

    public boolean isborrowed() {
        return isborrowed;
    }

    public void setborrowed(boolean isBorrowed) {
        this.isborrowed = isBorrowed;
    }

    public LocalDate getIssueDate() {
        return issuedate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issuedate = issueDate;
    }

    public Book getNext() {
        return next;
    }

    public void setNext(Book next) {
        this.next = next;
    }
	
	
}
