import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Book {

    private String bookID;
    private String title;
    private String author;
    private String subject;
    private String category;
    private boolean isIssued;
    private RequestProcess requestProcess = new RequestProcess();

    
    public Book(String bookID, String title, String author, String subject, String category, boolean isIssued) {
        
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.subject = subject;
        this.category = category;
        this.isIssued = isIssued;
    }

    public String getTitle()
    {
        return title;
    }

    public String getSubject()
    {
        return subject;
    }

    public String getAuthor()
    {
        return author;
    }

     public String getCategory()
    {
        return category;
    }
    
    public boolean getIssuedStatus()
    {
        return isIssued;
    }
    
    public void setIssuedStatus(boolean s)
    {
        isIssued = s;
    }
    
     public String getID()
    {
        return bookID;
    }

    public void printInfo()
    {
        System.out.println(bookID + "\t\t" + title + "\t\t" + author + "\t\t" + subject + "\t\t" + category + "\t\t" + isIssued);
    }

    @Override
    public String toString() {
        return bookID + "," + title + "," + author + "," + subject + "," + category + "," + isIssued;
    }


    // printing all hold req on a book.
    public void printRequests()
    {
        if (!requestProcess.requests.isEmpty())
        { 
            System.out.println("\nRequests are: ");
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");            
            System.out.println("No.\t\tBook's Title\t\t\tBorrower's Name\t\t\tRequest Date");
            System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
            
            for (int i = 0; i < requestProcess.requests.size(); i++)
            {                      
                System.out.print(i + "-" + "\t\t");
                requestProcess.requests.get(i).print();
            }
        }
        else
            System.out.println("\nNo Hold Requests.");                                
    }


     // Placing book on Hold
    public void placeBookOnHold(Borrower bor)
    {
        Request hr = new Request(bor,this, new Date());

        requestProcess.addHoldRequest(hr);        //Add this hold request to holdRequests queue of this book
        bor.addHoldRequest(hr); Transactions.save();      //Add this hold request to that particular borrower's class as well
        
        System.out.println("\nThe book " + title + " has been successfully placed on hold by borrower " + bor.getName() + ".\n");
    }


    // Request for booking a Book
    public void makeBookingRequest(Borrower borrower)
    {
        boolean makeRequest = true;

        //If that borrower has already borrowed that particular book. Then he isn't allowed to make request for that book. He will have to renew the issued book in order to extend the return deadline.
        for(int i=0;i<borrower.getBorrowedBooks().size();i++)
        {
            if(borrower.getBorrowedBooks().get(i).getBook()==this)
            {
                System.out.println("\n" + "You have already borrowed " + title);
                return;                
            }
        }
        
        
        //If that borrower has already requested for that particular book. Then he isn't allowed to make the same request again.
        for (int i = 0; i < requestProcess.requests.size(); i++)
        {
            if ((requestProcess.requests.get(i).getBorrower() == borrower))
            {
                makeRequest = false;    
                break;
            }
        }

        if (makeRequest)
        {
            placeBookOnHold(borrower);
        }
        else
            System.out.println("\nYou already have one hold request for this book.\n");
    }


    // changing Info of a Book
    public void changeBookInfo() throws IOException {
        String[] old={title,author,subject,category}; String[] values=old.clone();
        while(true) {
            System.out.println("Update: 1 Title, 2 Author, 3 Subject, 4 Category, 5 Save, 0 Cancel");
            int choice=ConsoleInput.number(); if(choice==0) return; if(choice==5) break;
            if(choice<1||choice>4) continue;
            String value=ConsoleInput.SCANNER.nextLine().trim();
            if(!Library.validField(value)) { System.out.println("Invalid field: blank or comma not allowed."); continue; }
            values[choice-1]=value;
        }
        title=values[0]; author=values[1]; subject=values[2]; category=values[3];
        if(Library.saveBooksToFile(Library.getInstance().getBooks(),"books.txt")) System.out.println("Book successfully updated.");
        else { title=old[0]; author=old[1]; subject=old[2]; category=old[3]; }
    }

    public void issueBook(Borrower borrower, Staff staff) {
        if(isIssued){System.out.println("Already issued.");return;}
        if(!getRequestsB().isEmpty() && getRequestsB().get(0).getBorrower()!=borrower){System.out.println("Reserved for another borrower.");return;}
        if(!getRequestsB().isEmpty()){Request r=getRequestsB().remove(0); borrower.removeHoldRequest(r);}
        setIssuedStatus(true); Borrow loan=new Borrow(borrower,this,staff,null,new Date(),null,false);
        Library.getInstance().addLoan(loan); borrower.addBorrowedBook(loan); Transactions.save(); System.out.println("Book issued. Due: "+loan.due);
    }
    public void returnBook(Borrower borrower,Borrow b,Staff staff){
        if(b.getReturnDate()!=null || b.getBorrower()!=borrower || b.getBook()!=this){System.out.println("Invalid return.");return;}
        setIssuedStatus(false); b.setReturnedDate(new Date()); b.setReceiver(staff); borrower.removeBorrowedBook(b); Transactions.save(); b.payFine(); Transactions.save(); System.out.println("Book returned.");
    }

     public ArrayList<Request> getRequestsB()
    {
        return requestProcess.requests;
    }

}
