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
        bor.addHoldRequest(hr);      //Add this hold request to that particular borrower's class as well
        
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
    public void changeBookInfo() throws IOException
    {
        Scanner scanner = new Scanner(System.in);
        int input;
        boolean stop = false;
        
        while(!stop){
            System.out.print("\nChoose to update: ");
            System.out.print("\n1- Update Title\n2- Author\n3- Subject\n4- Category\n5- Finish! \n\nNo: ");
            input = scanner.nextInt();
            scanner.nextLine();
            
            if(input == 1){
                System.out.print("\nEnter new Title: ");
                title = scanner.nextLine();

            } else if(input == 2) {
                System.out.print("Enter new Author: ");
                author = scanner.nextLine();

            } else if(input == 3) {
                System.out.print("\nEnter new Subject: ");
                subject = scanner.nextLine();

            } else if(input == 4){
                System.out.print("\nEnter new Category: ");
                category = scanner.nextLine();

            } else if(input == 5){
                stop = true;

            } else if(input >5 || input <= 0){
                System.out.print("\n------------------------------------");
                System.out.print("\nWrong input. Please choose 1-5 only.");
                System.out.print("\n------------------------------------\n");
            }
        }
        

        System.out.println("\nBook is successfully updated.");
        
    }

    public void issueBook(Borrower borrower, Staff staff)
    {        
        //First deleting the expired hold requests
        // Date today = new Date();        
        
        // ArrayList<HoldRequest> hRequests = holdRequestsOperations.holdRequests;
        
        // for (int i = 0; i < hRequests.size(); i++)
        // {
        //     HoldRequest hr = hRequests.get(i);            
            
        //     //Remove that hold request which has expired
        //     long days =  ChronoUnit.DAYS.between(today.toInstant(), hr.getRequestDate().toInstant());        
        //     days = 0-days;
            
        //     if(days>Library.getInstance().getHoldRequestExpiry())
        //     {
        //         holdRequestsOperations.removeHoldRequest();
        //         hr.getBorrower().removeHoldRequest(hr);
        //     } 
        // }
               
        if (isIssued)
        {
            System.out.println("\nThe book " + title + " is already issued.");
            System.out.println("Would you like to place the book on hold? (y/n)");
             
            // Scanner sc = new Scanner(System.in);
            // String choice = sc.next();
            
            // if (choice.equals("y"))
            // {                
            //     makeHoldRequest(borrower);
            // }
        }
        
        else
        {               
            // if (!holdRequestsOperations.holdRequests.isEmpty())
            // {
            //     boolean hasRequest = false;
                
            //     for (int i = 0; i < holdRequestsOperations.holdRequests.size() && !hasRequest;i++)
            //     {
            //         if (holdRequestsOperations.holdRequests.get(i).getBorrower() == borrower)
            //             hasRequest = true;
                        
            //     }
                
            //     if (hasRequest)
            //     {
            //         //If this particular borrower has the earliest request for this book
            //         if (holdRequestsOperations.holdRequests.get(0).getBorrower() == borrower)
            //             serviceHoldRequest(holdRequestsOperations.holdRequests.get(0));

            //         else
            //         {
            //             System.out.println("\nSorry some other users have requested for this book earlier than you. So you have to wait until their hold requests are processed.");
            //             return;
            //         }
            //     }
            //     else
            //     {
            //         System.out.println("\nSome users have already placed this book on request and you haven't, so the book can't be issued to you.");
                    
            //         System.out.println("Would you like to place the book on hold? (y/n)");

            //         Scanner sc = new Scanner(System.in);
            //         String choice = sc.next();
                    
            //         if (choice.equals("y"))
            //         {
            //             makeHoldRequest(borrower); 
            //         }                    
                    
            //         return;
            //     }               
            // }
                        
            //If there are no hold requests for this book, then simply issue the book.            
            setIssuedStatus(true);
            
            Borrow iHistory = new Borrow(borrower,this,staff,null,new Date(),null,false);
            
            Library.getInstance().addLoan(iHistory);
            borrower.addBorrowedBook(iHistory);
                                    
            System.out.print("\nThe book " + title + " is successfully issued to " + borrower.getName() + ".");
            System.out.print("\nIssued by: " + staff.getName() + "\n");            
        }
    }

    // Returning a Book
    public void returnBook(Borrower borrower, Borrow b, Staff staff)
    {
        b.getBook().setIssuedStatus(false);        
        b.setReturnedDate(new Date());
        b.setReceiver(staff);        
        
        borrower.removeBorrowedBook(b);
        
        b.payFine();
        
        System.out.println("\nThe book " + b.getBook().getTitle() + " is successfully returned by " + borrower.getName() + ".");
        System.out.println("\nReceived by: " + staff.getName());            
    }

     public ArrayList<Request> getRequestsB()
    {
        return RequestProcess.requests;
    }

}
