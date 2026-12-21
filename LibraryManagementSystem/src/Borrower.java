import java.util.ArrayList;

public class Borrower extends Person {

    private ArrayList<Borrow> borrowedBooks;
    private ArrayList<Request> requests;   

   

    public Borrower(String name, String address, String phoneNum)
    {
        super(name, address, phoneNum);
        borrowedBooks = new ArrayList();
        requests = new ArrayList();        
    }

    public void addBorrowedBook(Borrow iBook){
        borrowedBooks.add(iBook);
    }

    public void removeBorrowedBook(Borrow iBook){
        borrowedBooks.remove(iBook);
    } 

    public ArrayList<Borrow> getBorrowedBooks(){
        return borrowedBooks;
    }

    // Printing Book's Info Borrowed by Borrower
    public void printBorrowedBooks(){

        if (!borrowedBooks.isEmpty())
        { 
            System.out.println("\nBorrowed Books are: ");
            
            System.out.println("------------------------------------------------------------------------------");            
            System.out.println("No.\t\tTitle\t\t\tAuthor\t\t\tSubject");
            System.out.println("------------------------------------------------------------------------------");
            
            for (int i = 0; i < borrowedBooks.size(); i++)
            {                      
                System.out.print(i + "-" + "\t\t");
                borrowedBooks.get(i).getBook().printInfo();
                System.out.print("\n");
            }
        }else{
            System.out.println("\nNo borrowed books.");
        }
                            
    }

    // Printing Book's Info kept on Hold by Borrower
    public void printOnHoldBooks()
    {
        if (!requests.isEmpty())
        { 
            System.out.println("\nOn Hold Books are: ");
            
            System.out.println("------------------------------------------------------------------------------");            
            System.out.println("No.\t\tTitle\t\t\tAuthor\t\t\tSubject");
            System.out.println("------------------------------------------------------------------------------");
            
            for (int i = 0; i < requests.size(); i++)
            {                      
                System.out.print(i + "-" + "\t\t");
                requests.get(i).getBook().printInfo();
                System.out.print("\n");
            }
        }
        else
            System.out.println("\nNo On Hold books.");                
    }


    public void addHoldRequest(Request rq)
    {
        requests.add(rq);
    }

    public void removeHoldRequest(Request rq)
    {
        requests.remove(rq);
    }

    // TAMBAH SINI
    public double calculateTotalFine() {
        double total = 0.0;

        for (Borrow b : borrowedBooks) {
            total += b.getFineAmount();
        }

        return total;
    }


    @Override
    public void printInfo() {

        super.printInfo();

        printBorrowedBooks();
    }
    
    @Override
    public String toString() {
         String base = super.toString();
        return  base + "," +  "Borrower,";
    }
}

