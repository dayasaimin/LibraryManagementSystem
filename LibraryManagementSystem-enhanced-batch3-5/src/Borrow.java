
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Scanner;

public class Borrow
{
   
    private Borrower borrower;      
    private Book book;
    private Staff issuer;
    private Date issuedDate;
    private Date dateReturned;
    private Staff receiver;
    private boolean finePaid;
    Date due; int renewals;

    public Borrow(Borrower iBorrower, Book iBook, Staff i, Staff r, Date iDate, Date rDate, boolean fPaid){
        borrower = iBorrower;
        book = iBook;
        issuer = i;
        receiver = r;
        issuedDate = iDate;
        dateReturned = rDate;   
        finePaid = fPaid; due = Date.from(iDate.toInstant().plus(14, ChronoUnit.DAYS)); }

    public Book getBook()       //Returns the book
    { return book; }
    
    public Staff getIssuer()     //Returns the Staff Member who issued the book
    { return issuer; }
    
    public Staff getReceiver()  //Returns the Staff Member to whom book is returned
    { return receiver; }
    
    public Date getIssuedDate()     //Returns the date on which this particular book was issued
    { return issuedDate; } 

    public Date getReturnDate()     //Returns the date on which this particular book was returned
    { return dateReturned; }
    
    public Borrower getBorrower()   //Returns the Borrower to whom the book was issued
    { return borrower; }
    
    public boolean getFineStatus()  // Returns status of fine
    { return finePaid; }
    /*----------Setter FUNCs.---------------------*/
    public void setReturnedDate(Date dReturned)
    { dateReturned = dReturned; }
    
    public void setFineStatus(boolean fStatus)
    { finePaid = fStatus; }    
    
    public void setReceiver(Staff r)
    { receiver = r; }
    /*-------------------------------------------*/


    //Computes fine for a particular loan only
    public double computeFine1() {
        if(finePaid) return 0;
        java.time.ZoneId zone=java.time.ZoneId.systemDefault();
        long days=ChronoUnit.DAYS.between(due.toInstant().atZone(zone).toLocalDate(), (dateReturned==null?new Date():dateReturned).toInstant().atZone(zone).toLocalDate());
        return Math.max(0,days)*Library.getInstance().per_day_fine;
    }
    public void payFine() {
        double amount=computeFine1();
        if(amount==0){finePaid=true;return;}
        System.out.printf("Outstanding fine RM%.2f. Record payment? (Y/N)%n",amount);
        if(ConsoleInput.SCANNER.nextLine().trim().equalsIgnoreCase("Y")) finePaid=true;
    }
    public void renewIssuedBook(Date now) {
        if(dateReturned!=null || renewals>=1 || now.after(due) || !book.getRequestsB().isEmpty()){System.out.println("Renewal denied.");return;}
        due=Date.from(due.toInstant().plus(14,ChronoUnit.DAYS)); renewals++; Transactions.save(); System.out.println("Renewed. Due: "+due);
    }
    public double getFineAmount(){return computeFine1();}
}
