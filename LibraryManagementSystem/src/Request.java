import java.util.Date;

public class Request {
    
    Borrower borrower;
    Book book;
    Date requestDate;
    
    public Request(Borrower bor, Book b, Date reqDate) 
    {
        borrower = bor;
        book = b;
        requestDate = reqDate;
    }
    
    /*----- Getter FUNCs.--------*/
    public Borrower getBorrower()
    {
        return borrower;
    }
    
    public Book getBook()
    {
        return book;
    }
    
    public Date getRequestDate()
    {
        return requestDate;
    }
    /*--------------------------*/
    
    // Print Hold Request Info 
    public void print()
    {
        System.out.print(book.getTitle() + "\t\t\t\t" + borrower.getName() + "\t\t\t\t"  + requestDate + "\n");
    }
}