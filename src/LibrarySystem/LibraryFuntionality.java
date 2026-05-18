	package LibrarySystem;
	
	import java.time.LocalDate;
//	import java.util.Queue;
	import java.util.Stack;
	
	public class LibraryFuntionality {
	//this class contain all the functionalities for the management of this system
   public double TotalIncome=0; //to calculate the overall income of the system
		
	//we will create two linkedlist based stack for undo action Method 
		Stack<Book> undoActions=new Stack<Book>();//this will save the operation output of book node object
		Stack<String> descAction=new Stack<String>();//this will store the description of that action for better understanding
		
		//Starting point of our system Node		
		private Book head = null;

		//-------method to add a book
		public Book addBook(Book b,boolean isundo) {
			//if head is null so list empty
			if(head==null) {
				head=b;
		        System.out.println("Book added as first: " + b.getB_name());
		        if(!isundo) {
		        undoActions.push(b);
		        descAction.push("add");
		        }
				return head;
			}
			//current book to traversal the book in list
			Book currBook=head;
			//if currBOOK.next is null so it is the last node/book in the list
				while (currBook.next!=null) {
					currBook=currBook.next;
				}
				currBook.next=b;
			    System.out.println("Book added at end: " + b.getB_name());
			    if (!isundo) {
			    undoActions.push(b);
		        descAction.push("add");}
				return b;
		}

		public Book delBook(String name, int id, boolean isundo) {
		    if (head == null) {
		        System.out.println("Library is empty.");
		        return null;
		    }

		    // delete head
		    if (id == head.getId() && head.getB_name().equals(name)) {
		        System.out.println("Deleted Book: " + head.getB_name());
		        Book deleted = head;
		        head = head.next;
		        if (!isundo) {
		            undoActions.push(deleted);
		            descAction.push("delete");
		        }
		        return deleted;
		    }
		    // delete any other node
		    Book currBook = head;
		    while (currBook.next != null) {
		    	//Putting OR operator becuase even if ID not matches if name matches or Name not matched but ID becuase hard to recognize it
		        if (currBook.next.getId() == id || currBook.next.getB_name().equals(name)) {
		            System.out.println("Deleted Book: " + currBook.next.getB_name());
		            Book deleted = currBook.next;
		            currBook.next = currBook.next.next;
		            if (!isundo) {
		                undoActions.push(deleted);
		                descAction.push("delete");
		            }
		            return deleted;
		        }
		        currBook = currBook.next;
		    }

		    System.out.println("Book not found!");
		    return null;
		}
		
//		---Borrowed book method 
		public void borrowBook(int id,String client) {
			Book currBook=head;
			while (currBook!=null) {
				//if id is match then book is found
				if(currBook.getId()==id) {
					//if isborrowed is true then book is already borrowed the client will be added in the queue list
					if(currBook.isborrowed()) {
					    currBook.getBorrowQueue().add(client);	          
					    System.out.println(client + " added to wait Waiting list for the  " + currBook.getB_name());
					}
					//the book is not borrowed
					else {
						currBook.setborrowed(true);
						currBook.setIssueDate(LocalDate.now());
	                   currBook.setB_price(currBook.getB_price());
	                   System.out.println(client + " has borrowed " + currBook.getB_name());
	                   undoActions.push(currBook);
	                   descAction.push("borrow");
	                   return; 
			        }
				} 
				currBook = currBook.getNext();
			}
			 System.out.println("Book with ID " + id + " not found in the system.");
			}
		
//		------return book
		public void returnBook(int id, String client,LocalDate returnDate) {
		    Book currBook = head;
//		    same logic as borrowed book
		    while (currBook != null) {
		        if (currBook.getId() == id) {
		        	//this means book is not borrowed 
		            if (!currBook.isborrowed()) {
		                System.out.println("Book " + currBook.getB_name() + " was not borrowed.");
		                return;
		            }
		            
		            // store issue date before setting null becuase we will calculate the no if days it ws kept
		            LocalDate issueDate = currBook.getIssueDate();
		            
		            //this will store the days between issue date and the date it has return
		            long daysBorrowed = java.time.temporal.ChronoUnit.DAYS.between(issueDate, returnDate);
		            int fine = 500;
		            //if days are greater than 30 then a fine of rs500 will be applied on the 
		            if (daysBorrowed > 30) {
		                System.out.println("Book is overdue by "+daysBorrowed+" days so the fine is 500");
		                currBook.setB_price(currBook.getB_price()+fine);
		            }
		            else {
		                System.out.println("Book is not fine.");
					}
                       
		            // mark as returned
		            currBook.setborrowed(false);
		            currBook.setIssueDate(null);
	                System.out.println("Total bill is "+currBook.getB_price());
                    TotalIncome=TotalIncome+currBook.getB_price();
		            undoActions.push(currBook);
		            descAction.push("return");

		            // If queue not empty, issue to next person
		            if (!currBook.getBorrowQueue().isEmpty()) {
		                String nextClient = currBook.getBorrowQueue().poll();
		                currBook.setborrowed(true);
		                currBook.setIssueDate(LocalDate.now());
		                System.out.println("Book returned by " + client + 
		                                   ". Issued to next in queue: " + nextClient);
		            } else {
		                System.out.println("Book returned successfully by " + client);
		            }
		            return;
		        }
		        currBook = currBook.getNext();
		    }
		    System.out.println("Book with ID " + id + " not found.");
		}

		//undo action method 
		public void undoActioN() {
			//if the action stack is empty or the descAction then no action is Perofrmed  in the system
			if(undoActions.empty() || descAction.isEmpty()) {
				System.out.println("No action is perform so it can not undo");
				return;
			}
			else {
				//lastbook is the book on which action is performed of anytype
				Book lastBook=undoActions.pop();
				String actionName=descAction.pop();//name of action like add ,del
				 switch (actionName) {
				 case "add":
					    // delete the last node in the list (which is the added book)
					    if (head == lastBook) {
					        head = null; // only one book in list
					    } else {
					        Book curr = head;
					        while (curr.next != lastBook) { // find the node before last
					            curr = curr.next;
					        }
					        curr.next = null; // remove lastBook from end
					    }
					    System.out.println("Undo: Book addition reverted: " + lastBook.getB_name());
					    break;

	
			        case "delete":
			            // undo delete -> re-add the book
			            addBook(lastBook,true);
			            System.out.println("Undo: Book deletion reverted  " + lastBook.getB_name());
			            break;
	
			        case "borrow":
			            lastBook.setborrowed(false);
			            lastBook.setIssueDate(null);
			            System.out.println("Undo: Borrow action reverted  " + lastBook.getB_name());
			            break;
	
			        case "return":
			            lastBook.setborrowed(true);
			            lastBook.setIssueDate(LocalDate.now());
			            System.out.println("Undo: Return action reverted  " + lastBook.getB_name());
			            break;
	
			        default:
			            System.out.println("Unknown action type: " + actionName);
			            break;
			    }			
				
			}}
		
			//----searching method for books
			public Book searchBook(int id, String name) {
			   Book currBook=head;
			   if(currBook==null) {
               System.out.println("Then the list of book is empty first fill it");
               return null; }
			   
			   else {
				while (currBook!=null) {
					if(currBook.getId()==id || currBook.getB_name().equalsIgnoreCase(name)) {
		   	            System.out.println("The Book is found ");
					System.out.println("The name of the book is :"+currBook.getB_name());
					System.out.println("The name of the Author  is :"+currBook.getAuthor());
					System.out.println("The id of the book is :"+currBook.getId());
					System.out.println("The price of the book is :"+currBook.getB_price());
					System.out.println("-------------------------------------------------");
						return currBook;
				}	
				currBook=currBook.getNext();
				}
				return null;
			   }
			}
		
	//method to display all books available in linkedlist
		public void displayAllBooks() {
			Book currBook=head;
			if(currBook==null) {
				System.out.print("The list of books is empty.First fill it");
				return;
			}
			while (currBook!=null) {
				System.out.println("The name of the book is :"+currBook.getB_name());
				System.out.println("The name of the Author  is :"+currBook.getAuthor());
				System.out.println("The id of the book is :"+currBook.getId());
				System.out.println("-------------------------------------------------");
	            currBook=currBook.getNext();
			}
			System.out.println("All books are displayed.");
			return;
		}
		
	}
	
