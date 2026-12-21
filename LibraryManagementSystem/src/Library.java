import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Library {

    private ArrayList <Book> booksInLibrary; 
    private ArrayList <Person> persons; 
    private static Library obj;
    private ArrayList <Borrow> borrows;   
    private RequestProcess requestprocess = new RequestProcess();   

    public int book_return_deadline;                   //return deadline after which fine will be generated each day
    public double per_day_fine;

    public static Library getInstance()
    {
        if(obj==null)
        {
            obj = new Library();
        }
        
        return obj;
    }

    private Library()   // default cons.
    {
        // name = null;
        // librarian = null;
        // persons = new ArrayList();
    
        booksInLibrary = new ArrayList();
        persons = new ArrayList();
        borrows = new ArrayList();
    }


    public ArrayList<Person> getPersons()
    {
        return persons;
    }

    public void setPersons(ArrayList<Person> pList) {
        this.persons = pList;
    }

    public ArrayList<Book> getBooks()
    {
        return booksInLibrary;
    }

    //search book methods
    public ArrayList<Book> searchForBooks() throws IOException
    {
        int choice;
        String title = "", subject = "", author = "";
                
        Scanner sc = new Scanner(System.in);  
        
        while (true)
        {
            System.out.print("\nChoose search by: 1- Title 2- Subject 3- Author of Book: ");  
            choice = sc.nextInt();
            sc.nextLine();
            
            if (choice == 1|| choice == 2 || choice == 3)
                break;
            else
                System.out.println("\nWrong Input!");
        }

        if (choice == 1)
        {
            System.out.println("\nEnter the Title of the Book: ");              
            title = sc.nextLine();  
        }

        else if (choice == 2)
        {
            System.out.println("\nEnter the Subject of the Book: ");              
            subject = sc.nextLine();  
        }
        
        else
        {
            System.out.println("\nEnter the Author of the Book: ");              
            author = sc.nextLine();              
        }
        
        ArrayList<Book> matchedBooks = new ArrayList();
        
        //Retrieving all the books which matched the user's search query
        for(int i = 0; i < booksInLibrary.size(); i++)
        {
            Book b = booksInLibrary.get(i);
            
            if (choice == 1)
            { 
                if (b.getTitle().equals(title))
                    matchedBooks.add(b);
            }
            else if (choice == 2)
            { 
                if (b.getSubject().equals(subject))
                    matchedBooks.add(b);
            }
            else
            {
                if (b.getAuthor().equals(author))
                    matchedBooks.add(b);                
            }
        }
        
        //Printing all the matched Books
        if (!matchedBooks.isEmpty())
        {
            System.out.println("\nThese books are found: \n");
                        
            System.out.println("----------------------------------------------------------------------------------------------------------------------");            
            System.out.println("No.\t\tBookID\t\tTitle\t\tAuthor\t\tSubject\t\tCategory\t\tIs Issued?");
            System.out.println("----------------------------------------------------------------------------------------------------------------------");
            
            for (int i = 0; i < matchedBooks.size(); i++)
            {                      
                System.out.print(i  + "\t\t");
                matchedBooks.get(i).printInfo();
                System.out.print("\n");
            }
            
            return matchedBooks;
        }
        else
        {
            System.out.println("\nSorry. No Books were found related to your query.");
            return null;
        }
    }

    
    //create book method
    public void createBook(String bookID, String title, String author, String subject, String category, boolean isIssued)
    {
        Book b = new Book(bookID, title, author, subject, category, false);
        addBookinLibrary(b);
        
        System.out.println("\nBook with Title " + b.getTitle() + " is successfully created.");
    }

    public void addBookinLibrary(Book b)
    {
        booksInLibrary.add(b);
        saveBooksToFile(booksInLibrary, "books.txt");
    }

    public static void saveBooksToFile(ArrayList<Book> bookList, String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            for (Book b : bookList) {
                writer.write(b.toString() + "\n");
            }
            System.out.println("User details saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public ArrayList<Book> loadBooksFromFile(String filename) {

        ArrayList<Book> bookList = new ArrayList<>();
        
        try (Scanner fileScanner = new Scanner(new File(filename))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");
                String bookID = data[0];
                String title = data[1];
                String author = data[2];
                String subject = data[3];
                String category = data[4];
                boolean isIssued = Boolean.parseBoolean(data[5]);
                Book b = new Book(bookID, title, author, subject, category, isIssued);
                booksInLibrary.add(b);
            }
            System.out.println("Books loaded from " + filename);
        } catch (Exception e) {
            System.out.println("Could not read books file: " + e.getMessage());
        }
        return booksInLibrary;
    }

    //view books list
    public void viewAllBooks()
    {
        if (!booksInLibrary.isEmpty())
        { 
            System.out.println("\nBooks are: ");
            
            System.out.println("----------------------------------------------------------------------------------------------------------------------");            
            System.out.println("No.\t\tBookID\t\tTitle\t\tAuthor\t\tSubject\t\tCategory\t\tIs Issued?");
            System.out.println("----------------------------------------------------------------------------------------------------------------------");
            
            for (int i = 0; i < booksInLibrary.size(); i++)
            {                      
                System.out.print(i + "\t\t");
                booksInLibrary.get(i).printInfo();
                System.out.print("\n");
            }
        }
        else
            System.out.println("\nCurrently, Library has no books.");                
    }

    public void removeBookfromLibrary(Book b)  
    {
        boolean delete = true;
        
        //Checking if this book is currently borrowed by some borrower
        for (int i = 0; i < persons.size() && delete; i++)
        {
            if (persons.get(i).getClass().getSimpleName().equals("Borrower"))
            {
                ArrayList<Borrow> borBooks = ((Borrower)(persons.get(i))).getBorrowedBooks();
                
                for (int j = 0; j < borBooks.size() && delete; j++)
                {
                    if (borBooks.get(j).getBook() == b)
                    {
                        delete = false;
                        System.out.println("This particular book is currently borrowed by some borrower.");
                    }
                }              
            }
        }
        
        if (delete)
        {
           ArrayList<Request> hRequests = b.getRequestsB();
            
            if(!hRequests.isEmpty())
            {
                System.out.println("\nThis book might be on hold requests by some borrowers. Deleting this book will delete the relevant hold requests too.");
                System.out.println("Do you still want to delete the book? (Y/N)");
                
                Scanner sc = new Scanner(System.in);
                
                while (true)
                {
                    String choice = sc.next();
                    
                    if(choice.equals("Y") || choice.equals("N"))
                    {
                        if(choice.equals("N"))
                        {
                            System.out.println("\nDelete Unsuccessful.");
                            return;
                        }                            
                        else
                        {
                            //Empty the books hold request array
                            //Delete the hold request from the borrowers too
                            for (int i = 0; i < hRequests.size() && delete; i++)
                            {
                                Request hr = hRequests.get(i);
                                hr.getBorrower().removeHoldRequest(hr);
                                requestprocess.removeHoldRequest();
                                System.out.println("The book is successfully removed.");
                                booksInLibrary.remove(b);
                                return;
                            }
                        }
                    }
                    else
                        System.out.println("Invalid Input. Enter (Y/N): ");
                }
                
            }
            else
                System.out.println("\nThis book has no hold requests.");
                System.out.println("Currently this book is not borrowed by anyone.");
                booksInLibrary.remove(b);
                saveBooksToFile(booksInLibrary, "books.txt");
                System.out.println("The book is successfully removed.");
        }
        else
            System.out.println("\nDelete Unsuccessful.");
    }

    public Borrower findBorrower()
    {
        
        System.out.println("\nEnter Borrower's Name: ");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
      
        for (Person p : this.persons) {
            if (p.getName().equals(name)) {
                if (p instanceof Borrower) {
                    System.out.println("\nSuccess! Borrower found.");
                    return (Borrower) p;
                } else {
                    System.out.println("\nName found, but this is not a Borrower!");
                    return null;
                }
            }
        }

        System.out.println("\nSorry, no Borrower matched this name.");
        return null;
    }

    // History when a Book was Issued and was Returned!
    public void viewHistory()
    {
        if (!borrows.isEmpty())
        { 
            System.out.println("\nIssued Books are: ");
            
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");            
            System.out.println("No.\tBook's Title\t\t\tBorrower's Name\t\tIssuer's Name\t\t\tIssued Date\t\t\t\tReceiver's Name\t\tReturned Date\t\t\tFine Paid");
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
            
            for (int i = 0; i < borrows.size(); i++)
            {    
                if(borrows.get(i).getIssuer()!=null)
                    System.out.print(i + "-\t" + borrows.get(i).getBook().getTitle() + "\t\t\t\t" + borrows.get(i).getBorrower().getName() + "\t\t" + borrows.get(i).getIssuer().getName() + "\t\t\t" + borrows.get(i).getIssuedDate());
                
                if (borrows.get(i).getReceiver() != null)
                {
                    System.out.print("\t\t\t" + borrows.get(i).getReceiver().getName() + "\t\t\t" + borrows.get(i).getReturnDate() +"\t   " + borrows.get(i).getFineStatus() + "\n");
                }
                else
                    System.out.print("\t\t" + "--" + "\t\t\t" + "--" + "\t\t\t\t" + "--" + "\n\n");
            }
        }
        else {
            System.out.println("\nNo issued books.");
        }                        
    }

    public void addLoan(Borrow l)
    {
        borrows.add(l);
    }

    public void addPerson(Person p) 
    {
        persons.add(p);
    }

}
