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

    public int book_return_deadline = 14;                   //return deadline after which fine will be generated each day
    public double per_day_fine = 0.50;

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

    public ArrayList<Book> searchForBooks() throws IOException {
        int choice;
        do { System.out.println("Search: 1 Title, 2 Subject, 3 Author, 4 ID, 5 Category, 0 Cancel"); choice=ConsoleInput.number(); } while(choice<0 || choice>5);
        if(choice==0) return null;
        System.out.println("Enter search text:");
        String query=ConsoleInput.SCANNER.nextLine().trim().toLowerCase(java.util.Locale.ROOT);
        if(query.isEmpty()) { System.out.println("Search cannot be empty."); return null; }
        ArrayList<Book> matches=new ArrayList<>();
        for(Book b:booksInLibrary) {
            String value=choice==1?b.getTitle():choice==2?b.getSubject():choice==3?b.getAuthor():choice==4?b.getID():b.getCategory();
            if(value.toLowerCase(java.util.Locale.ROOT).contains(query)) matches.add(b);
        }
        if(matches.isEmpty()) { System.out.println("No matching books."); return null; }
        for(int i=0;i<matches.size();i++) { System.out.print(i+"\t"); matches.get(i).printInfo(); }
        return matches;
    }
    static boolean validField(String value) { return value!=null && !value.trim().isEmpty() && !value.contains(",") && !value.contains("\n") && !value.contains("\r"); }
    public void createBook(String id,String title,String author,String subject,String category,boolean issued) {
        if(!validField(id)||!validField(title)||!validField(author)||!validField(subject)||!validField(category)) { System.out.println("Invalid book fields: blank or comma not allowed."); return; }
        for(Book b:booksInLibrary) if(b.getID().equalsIgnoreCase(id.trim())) { System.out.println("Duplicate book ID."); return; }
        if(issued) { System.out.println("New books must be available."); return; }
        addBookinLibrary(new Book(id.trim(),title.trim(),author.trim(),subject.trim(),category.trim(),false));
    }
    public void addBookinLibrary(Book b) {
        booksInLibrary.add(b);
        if(saveBooksToFile(booksInLibrary,"books.txt")) System.out.println("Book successfully created.");
        else booksInLibrary.remove(b);
    }
    public static boolean saveBooksToFile(ArrayList<Book> list,String filename) {
        java.nio.file.Path target=java.nio.file.Paths.get(filename).toAbsolutePath(), temp=null;
        try {
            temp=java.nio.file.Files.createTempFile(target.getParent(),"books-",".tmp");
            ArrayList<String> lines=new ArrayList<>(); for(Book b:list) lines.add(b.toString());
            java.nio.file.Files.write(temp,lines,java.nio.charset.StandardCharsets.UTF_8);
            java.nio.file.Files.move(temp,target,java.nio.file.StandardCopyOption.ATOMIC_MOVE,java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch(IOException e) { System.out.println("Book save failed: "+e.getMessage()); return false; }
        finally { if(temp!=null) try { java.nio.file.Files.deleteIfExists(temp); } catch(IOException ignored) {} }
    }
    public ArrayList<Book> loadBooksFromFile(String filename) {
        ArrayList<Book> loaded=new ArrayList<>(); java.util.HashSet<String> ids=new java.util.HashSet<>();
        try {
            for(String line:java.nio.file.Files.readAllLines(java.nio.file.Paths.get(filename),java.nio.charset.StandardCharsets.UTF_8)) {
                String[] d=line.split(",",-1);
                if(d.length!=6 || !validField(d[0]) || !validField(d[1]) || !validField(d[2]) || !validField(d[3]) || !validField(d[4]) || !(d[5].equals("true")||d[5].equals("false")) || !ids.add(d[0].trim().toLowerCase(java.util.Locale.ROOT))) throw new IOException("Invalid or duplicate book record");
                loaded.add(new Book(d[0],d[1],d[2],d[3],d[4],Boolean.parseBoolean(d[5])));
            }
            booksInLibrary.clear(); booksInLibrary.addAll(loaded); System.out.println("Books loaded from "+filename);
        } catch(IOException e) { throw new IllegalStateException("Cannot safely load books: "+e.getMessage(),e); }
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

    public void removeBookfromLibrary(Book b) {
        if(b.getIssuedStatus() || !b.getRequestsB().isEmpty()) { System.out.println("Cannot delete issued or reserved book."); return; }
        for(Borrow loan:borrows) if(loan.getBook()==b) { System.out.println("Cannot delete borrowed book."); return; }
        System.out.println("Confirm delete "+b.getID()+"? (Y/N)");
        if(!ConsoleInput.SCANNER.nextLine().trim().equalsIgnoreCase("Y")) { System.out.println("Delete cancelled."); return; }
        int index=booksInLibrary.indexOf(b); if(index<0) return;
        booksInLibrary.remove(index);
        if(saveBooksToFile(booksInLibrary,"books.txt")) System.out.println("Book successfully removed."); else booksInLibrary.add(index,b);
    }

    public Borrower findBorrower()
    {
        
        System.out.println("\nEnter Borrower ID: ");
        Scanner scanner = ConsoleInput.SCANNER;
        String name = scanner.nextLine().trim();
      
        for (Person p : this.persons) {
            if (Integer.toString(p.getID()).equals(name)) {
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

    public ArrayList<Borrow> getLoans() { return borrows; }
    public void addLoan(Borrow l)
    {
        borrows.add(l);
    }

    public void addPerson(Person p) 
    {
        persons.add(p);
    }

}
