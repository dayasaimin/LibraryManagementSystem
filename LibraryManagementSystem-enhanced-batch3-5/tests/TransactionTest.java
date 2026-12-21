import java.util.*;
public class TransactionTest {
 static void check(boolean b,String label){if(!b)throw new AssertionError(label);System.out.println("PASS "+label);}
 public static void main(String[] args)throws Exception{
 Library l=Library.getInstance();l.setPersons(LibraryManagementSystem.readUsersFromFile("users.txt"));l.loadBooksFromFile("books.txt");Transactions.load();
 Book b=l.getBooks().get(0);Borrower p=(Borrower)Transactions.person("2"),q=(Borrower)Transactions.person("4");Staff s=(Staff)Transactions.person("0");
 if(args.length>0){check(b.getIssuedStatus(),"restart active loan");check(q.getBorrowedBooks().size()==1,"restart borrower link");check(l.getLoans().size()==2,"restart history");return;}
 b.makeBookingRequest(p);b.makeBookingRequest(p);check(b.getRequestsB().size()==1,"duplicate hold rejected");b.issueBook(q,s);check(!b.getIssuedStatus(),"queue priority");b.issueBook(p,s);check(b.getIssuedStatus()&&b.getRequestsB().isEmpty(),"issue and consume hold");Borrow loan=p.getBorrowedBooks().get(0);loan.renewIssuedBook(new Date());check(loan.renewals==1,"renewal");loan.renewIssuedBook(new Date());check(loan.renewals==1,"renewal limit");b.makeBookingRequest(q);loan.due=new Date(System.currentTimeMillis()-3*86400000L);check(loan.computeFine1()==1.5,"overdue fine");b.returnBook(p,loan,s);check(!b.getIssuedStatus()&&p.getBorrowedBooks().isEmpty(),"return");check(p.calculateTotalFine()==1.5,"unpaid returned fine retained");b.issueBook(q,s);check(b.getIssuedStatus(),"next reservation issued");
 }
}
