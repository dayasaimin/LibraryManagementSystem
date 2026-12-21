import java.nio.file.*;
import java.util.*;
import java.io.*;
final class Transactions {
 static final Path FILE=Paths.get("transactions.txt");
 static void save() {
  Library l=Library.getInstance(); Path tmp=null;
  try {
   List<String> rows=new ArrayList<>();
   for(Borrow b:l.getLoans()) rows.add(String.join(",","L",b.getBook().getID(),""+b.getBorrower().getID(),""+b.getIssuer().getID(),""+b.getIssuedDate().getTime(),""+b.due.getTime(),b.getReturnDate()==null?"-":""+b.getReturnDate().getTime(),b.getReceiver()==null?"-":""+b.getReceiver().getID(),""+b.getFineStatus(),""+b.renewals));
   for(Book b:l.getBooks()) for(Request r:b.getRequestsB()) rows.add("R,"+b.getID()+","+r.getBorrower().getID()+","+r.getRequestDate().getTime());
   tmp=Files.createTempFile(FILE.toAbsolutePath().getParent(),"transactions-",".tmp"); Files.write(tmp,rows); Files.move(tmp,FILE,StandardCopyOption.ATOMIC_MOVE,StandardCopyOption.REPLACE_EXISTING);
  } catch(IOException e){throw new IllegalStateException("Transaction save failed; restart before continuing",e);} finally {if(tmp!=null)try{Files.deleteIfExists(tmp);}catch(IOException ignored){}}
 }
 static Person person(String id){return Library.getInstance().getPersons().stream().filter(p->p.getID()==Integer.parseInt(id)).findFirst().orElseThrow();}
 static Book book(String id){return Library.getInstance().getBooks().stream().filter(b->b.getID().equals(id)).findFirst().orElseThrow();}
 static Date date(String s){return new Date(Long.parseLong(s));}
 static void load() throws IOException {
  Library l=Library.getInstance(); for(Book b:l.getBooks()) b.setIssuedStatus(false);
  if(!Files.exists(FILE)) return;
  for(String row:Files.readAllLines(FILE)) {String[] a=row.split(",",-1); Book b=book(a[1]); Borrower p=(Borrower)person(a[2]);
   if(a[0].equals("L")&&a.length==10){Borrow loan=new Borrow(p,b,(Staff)person(a[3]),a[7].equals("-")?null:(Staff)person(a[7]),date(a[4]),a[6].equals("-")?null:date(a[6]),Boolean.parseBoolean(a[8])); loan.due=date(a[5]); loan.renewals=Integer.parseInt(a[9]); l.addLoan(loan); if(loan.getReturnDate()==null){if(b.getIssuedStatus())throw new IOException("Duplicate active loan"); b.setIssuedStatus(true); p.addBorrowedBook(loan);}}
   else if(a[0].equals("R")&&a.length==4){Request r=new Request(p,b,date(a[3])); b.getRequestsB().add(r); p.addHoldRequest(r);} else throw new IOException("Invalid transaction record");
  }
 }
}
