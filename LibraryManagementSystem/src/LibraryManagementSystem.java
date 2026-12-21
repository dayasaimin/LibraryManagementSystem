import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class LibraryManagementSystem {
    public static void main(String[] args) throws Exception {


        ArrayList<Person> userList = readUsersFromFile("users.txt"); //load and read txt file, save user data
        Library lib = Library.getInstance(); 

        lib.setPersons(userList);

        ArrayList<Book> booksInLibrary = lib.loadBooksFromFile("books.txt");
        ArrayList<Staff> staffList = new ArrayList<>(); //admin, librarian, clerk
        Scanner scanner = new Scanner(System.in);
        
        WelcomeMessage welcome = new LibraryWelcome();
        welcome.displayWelcome();
        System.out.print("Choose function: ");   
        
        try {

            int choice = scanner.nextInt();
            scanner.nextLine();
            
            if(choice == 1){

                System.out.println("\n========= USER LOGIN =========");
                System.out.print("Enter name: ");
                String nameLog = scanner.nextLine();
                System.out.println("==============================\n");

                Person loggedInUser = Person.login(nameLog, userList);

                if (loggedInUser != null) {
                    // Check type
                    if (loggedInUser instanceof Librarian) {
                        System.out.println("Login success!");
                        System.out.println("Logged in as Librarian!");
                        Librarian librarian = (Librarian) loggedInUser; 

                        boolean stop = false;
                        while(!stop){

                            System.out.println("--------------------------------------------------------");
                            System.out.println("\tWelcome to Librarian's Portal");
                            System.out.println("--------------------------------------------------------");
                            System.out.println("Following Functionalities are available: \n");
                            System.out.println("1- Search a Book");
                            System.out.println("2- Place a Book on hold");
                            System.out.println("3- Check Personal Info of Borrower");
                            System.out.println("4- Check Total Fine of Borrower");      
                            System.out.println("5- Check Hold Requests Queue of a Book");                        
                            System.out.println("6- Check out a Book");
                            System.out.println("7- Check in a Book");                        
                            System.out.println("8- Renew a Book");
                            System.out.println("9- Add a new Borrower");
                            System.out.println("10- Update a Borrower's Info");
                            System.out.println("11- Add new Book");
                            System.out.println("12- View all Book");
                            System.out.println("13- Remove a Book");
                            System.out.println("14- Change a Book's Info");
                            System.out.println("15- Check Personal Info of Clerk"); 
                          //  System.out.println("16- View Issued Books History");                       
                            System.out.println("16- Logout");
                            
                            System.out.println("\n--------------------------------------------------------");

                            System.out.print("\nEnter Choice: ");
                            int systemChoice = scanner.nextInt();
                            scanner.nextLine();

                            if(systemChoice == 16){
                                System.out.println("Logging out...");
                                stop = true;
                                return;
                            }
                            else if(systemChoice >= 17 || systemChoice <= 0) {
                                System.out.println("\nPlease enter number 1-16 only...\n");
                            }
                            allFunctionalities(loggedInUser,systemChoice);
                        }

                    } else if (loggedInUser instanceof Clerk) {
                        System.out.println("Login success!");
                        System.out.println("Logged in as Clerk!");
                        Clerk clerk = (Clerk) loggedInUser; 

                        boolean stop = false;
                        while(!stop){

                            System.out.println("--------------------------------------------------------");
                            System.out.println("\tWelcome to Clerk's Portal");
                            System.out.println("--------------------------------------------------------");
                            System.out.println("Following Functionalities are available: \n");
                            System.out.println("1- Search a Book");
                            System.out.println("2- Place a Book on hold");
                            System.out.println("3- Check Personal Info of Borrower");
                            System.out.println("4- Check Total Fine of Borrower");      
                            System.out.println("5- Check Hold Requests Queue of a Book");                        
                            System.out.println("6- Check out a Book");
                            System.out.println("7- Check in a Book");                        
                            System.out.println("8- Renew a Book");
                            System.out.println("9- Add a new Borrower");
                            System.out.println("10- Update a Borrower's Info"); 
                          //  System.out.println("16- View Issued Books History");                       
                            System.out.println("11- Logout");
                            
                            System.out.println("\n--------------------------------------------------------");

                            System.out.print("\nEnter Choice: ");
                            int systemChoice = scanner.nextInt();
                            scanner.nextLine();

                            if(systemChoice == 11){
                                System.out.println("Logging out...");
                                stop = true;
                                return;
                            }else{
                                allFunctionalities(loggedInUser,systemChoice);
                            }

                           
                        }

                    } else {
                        System.out.println("Login success!");
                        System.out.println("Logged in as Borrower!");
                        Borrower borrower = (Borrower) loggedInUser; 

                        boolean stop = false;
                        while(!stop){

                            System.out.println("--------------------------------------------------------");
                            System.out.println("\tWelcome to Borrower's Portal");
                            System.out.println("--------------------------------------------------------");
                            System.out.println("Following Functionalities are available: \n");
                            System.out.println("1- Search a Book");
                            System.out.println("2- Place a Book on hold");
                            System.out.println("3- Check Personal Info of Borrower");
                            System.out.println("4- Check Total Fine of Borrower");      
                            System.out.println("5- Check Hold Requests Queue of a Book");                         
                            System.out.println("6- Logout");
                            
                            System.out.println("\n--------------------------------------------------------");

                            System.out.print("\nEnter Choice: ");
                            int systemChoice = scanner.nextInt();
                            scanner.nextLine();

                            if(systemChoice == 6){
                                System.out.println("Logging out...");
                                stop = true;
                                return;
                            }else{
                                allFunctionalities(loggedInUser,systemChoice);
                            }

                           
                        }

                    }

                   
                }


            } else if (choice == 2) {

                System.out.println("\n======== ADMIN LOGIN =========");
                System.out.print("Enter name: ");
                String nameLog = scanner.nextLine();
                System.out.println("==============================\n");

                Person loggedInUser = Person.login(nameLog, userList);

                if (loggedInUser != null) {
                    if (loggedInUser instanceof Admin) {
                        System.out.println("Login success!");
                        System.out.println("Logged in as Admin!");
                        Admin admin = (Admin) loggedInUser; 

                        boolean stop = false;
                        while(!stop){

                            System.out.println("--------------------------------------------------------");
                            System.out.println("\tWelcome to Admin's Portal");
                            System.out.println("--------------------------------------------------------");
                            System.out.println("Following Functionalities are available: \n");
                            System.out.println("1- Search a Book");
                            System.out.println("2- Place a Book on hold");
                            System.out.println("3- Check Personal Info of Borrower");
                            System.out.println("4- Check Total Fine of Borrower");      
                            System.out.println("5- Check Hold Requests Queue of a Book");                        
                            System.out.println("6- Check out a Book");
                            System.out.println("7- Check in a Book");                        
                            System.out.println("8- Renew a Book");
                            System.out.println("9- Add a new Borrower");
                            System.out.println("10- Update a Borrower's Info");
                            System.out.println("11- Add new Book");
                            System.out.println("12- View all Book");
                            System.out.println("13- Remove a Book");
                            System.out.println("14- Change a Book's Info");
                            System.out.println("15- Check Personal Info of Clerk"); 
                            System.out.println("16- View Issued Books History");
                            System.out.println("17- Create User");                           
                            System.out.println("18- View All User Details");
                            System.out.println("19- Logout");
                            System.out.println("\n--------------------------------------------------------");

                            System.out.print("\nEnter Choice: ");
                            int systemChoice = scanner.nextInt();
                            scanner.nextLine();

                            if(systemChoice == 18){
                                System.out.println("\n======== All User Details ========");
                                for (Person u : userList) {
                                    u.printInfo();
                                }
                            }else if(systemChoice == 19){
                                System.out.println("Logging out...");
                                stop = true;
                                return;
                            }
                            else if(systemChoice == 17){
                                System.out.println("Create user");

                                System.out.print("How many users do you want to create? ");
                                int numPerson = scanner.nextInt();
                                scanner.nextLine(); // clear buffer

                                for (int i = 0; i < numPerson; i++) {
                                    System.out.println("\n======== Create User ========");
                                    System.out.println("\nCreating user #" + (i + 1));

                                    System.out.println("Choose user type to create: 1. Staff 2. Borrower");
                                    System.out.print("Enter choice: ");

                                    int userType = scanner.nextInt();
                                    scanner.nextLine(); // clear newline

                                    System.out.print("\nEnter name: ");
                                    String name = scanner.nextLine();
                                    System.out.print("Enter address: ");
                                    String address = scanner.nextLine();
                                    System.out.print("Enter phone number: ");
                                    String phoneNo = scanner.nextLine();


                                    if (userType == 1) {

                                        
                                        System.out.print("Enter staff salary: ");
                                        int salary = scanner.nextInt();
                                        scanner.nextLine(); // Add this line to clear newline

                                        Staff staff = new Staff(name, address, phoneNo, salary);
                                    

                                        System.out.println("\nChoose staff type to create: 1. Admin 2. Librarian 3. Clerk");
                                        System.out.print("Enter choice: ");
                                        int staffType = scanner.nextInt();
                                        scanner.nextLine(); // Add this line to clear newline

                                        switch (staffType) {
                                            case 1:
                                                System.out.print("\nEnter admin role: ");
                                                String role = scanner.nextLine();
                                                System.out.print("Enter job description: ");
                                                String jobDesc = scanner.nextLine();

                                                Admin admin1 = new Admin(name, address, phoneNo, salary, role, jobDesc);
                                                userList.add(admin1);
                                                staffList.add(admin1);
                                                break;
                                            case 2:
                                                System.out.print("\nEnter library office number: ");
                                                int officeNo = scanner.nextInt();
                                                scanner.nextLine(); // Add this line to clear newline

                                                Librarian librarian = new Librarian(name, address, phoneNo, salary, officeNo);
                                                userList.add(librarian);
                                                staffList.add(librarian);
                                                break;
                                            case 3:
                                                System.out.print("\nEnter desk number: ");
                                                int deskNo = scanner.nextInt();
                                                scanner.nextLine(); //  Add this line to clear newline
                                                System.out.print("Enter shift: ");
                                                String shift = scanner.nextLine();
                                                
                                                Clerk clerk = new Clerk(name, address, phoneNo, salary, deskNo, shift);
                                                userList.add(clerk);
                                                staffList.add(clerk);
                                                break;
                                            default:
                                                System.out.println("Invalid choice. Skipping...");
                                                break;
                                        }
                                    
                                    } else if (userType == 2){
                                    
                                        Borrower borrower = new Borrower(name, address, phoneNo);
                                        userList.add(borrower);
                                    
                                    }

                                }

                                saveUsersToFile(userList, "users.txt");



                            }else{
                                allFunctionalities(loggedInUser,systemChoice);
                            }

                           
                        }
                

                    }

                }

            }else if(choice == 3){

                System.out.println("\nExiting...\n");

                // System.out.println("\n======== All User Details ========");
                // for (Person u : userList) {
                //     u.printInfo();
                // }   
            }
            else if(choice >= 3 || choice <=0)
            {
                System.out.println("--------------------------------------------");
                System.out.println("Wrong Choice. Please choose number 1-3 only.");
                System.out.println("--------------------------------------------");
            }

        } catch (InputMismatchException e) {

            System.out.println("--------------------------------------------");
            System.out.println("Invalid input. Please enter a valid integer.");
            System.out.println("--------------------------------------------");

        } catch (Exception e) {

            System.out.println("-----------------------------------------");
            System.out.println("Unexpected error: " + e);
            System.out.println("-----------------------------------------");

        }           
    }


    //function save user creation in txt file. !!!!! PLEASE DO NOT TOUCH !!!!!
    public static void saveUsersToFile(ArrayList<Person> userList, String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            for (Person p : userList) {
                writer.write(p.toString() + "\n");
            }
            System.out.println("User details saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }


    //function to read user details in txt file 
    public static ArrayList<Person> readUsersFromFile(String filename) {
        ArrayList<Person> userList = new ArrayList<>();
        Library lib = Library.getInstance();

        try (Scanner fileScanner = new Scanner(new java.io.File(filename))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                //String type = data[0];
                //int id = Integer.parseInt(data[1]);
                String name = data[1];
                String address = data[2];
                String phoneNo = data[3];
                String type = data[4];

                // Set nextId correctly if needed
                // if (id >= Person.nextId) {
                //     Person.nextId = id + 1;
                // }

                switch (type) {
                    case "Admin":
                        int salary = Integer.parseInt(data[5]);
                        String role = data[6];
                        String jobDesc = data[7];
                        Admin admin = new Admin(name, address, phoneNo, salary, role, jobDesc);
                        //admin.id = id; // keep original id
                        userList.add(admin);
                       // lib.setPersons(userList);
                        break;

                    case "Librarian":
                        int salary1 = Integer.parseInt(data[5]);
                        int officeNo = Integer.parseInt(data[6]);
                        Librarian librarian = new Librarian(name, address, phoneNo, salary1, officeNo);
                        //admin.id = id; // keep original id
                        userList.add(librarian);
                        //lib.setPersons(userList);
                        break;

                    case "Clerk":
                        int salary2 = Integer.parseInt(data[5]);
                        int deskNo = Integer.parseInt(data[6]);
                        String shift = data[7];
                        Clerk clerk = new Clerk(name, address, phoneNo, salary2, deskNo, shift);
                        //lib.setPersons(userList);
                        //admin.id = id; // keep original id
                        userList.add(clerk);
                        break;

                    case "Staff":
                        salary = Integer.parseInt(data[5]);
                        Staff staff = new Staff(name, address, phoneNo, salary);
                       // lib.setPersons(userList);
                        //staff.id = id;
                        userList.add(staff);
                        break;

                    case "Borrower":
                        Borrower borrower = new Borrower(name, address, phoneNo);
                       // borrower.id = id;
                        userList.add(borrower);
                       // lib.setPersons(userList);
                        break;

                    
                }
            }
            System.out.println("Users loaded from " + filename);
        } catch (Exception e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
        return userList;
    }

    public static void appendUserToFile(Person p, String filename)
    {
        try (FileWriter writer = new FileWriter(filename, true))
        { // true = append mode
            writer.write(p.toString() + "\n");
            System.out.println("User details appended to " + filename);
        }
        catch (IOException e)
        {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }



    //take input from table number
    public static int takeInput(int min, int max)
    {    
        String choice;
        Scanner input = new Scanner(System.in);        
        
        while(true)
        {
            System.out.print("\nEnter Choice by No: ");
            choice = input.next();

            if((!choice.matches(".*[a-zA-Z]+.*")) && (Integer.parseInt(choice) > min && Integer.parseInt(choice) < max))
            {
                return Integer.parseInt(choice);
            } else {
                System.out.println("\nInvalid Input.");
            }
                
        }
          
    }


    public static void allFunctionalities(Person person, int choice) throws IOException
    {
        Library lib = Library.getInstance();
        
        Scanner scanner = new Scanner(System.in);
        int input = 0;
        
        //search book
        if (choice == 1){

            lib.searchForBooks();

        } else if (choice == 2){

            ArrayList<Book> books = lib.searchForBooks();
            if (books != null) {

                input = takeInput(-1,books.size());
                Book book1 = books.get(input);
                
                if("Clerk".equals(person.getClass().getSimpleName()) || "Librarian".equals(person.getClass().getSimpleName()) || "Admin".equals(person.getClass().getSimpleName()))
                {         
                    //find borrower user       
                    Borrower brw = lib.findBorrower();

                    if (brw != null){
                        book1.makeBookingRequest(brw);
                    }
                        
                } else {
                    book1.makeBookingRequest((Borrower)person);
                }              
                   
            }

        } else if (choice == 3) { // Check Personal Info of Borrower
                
                Borrower borrower = lib.findBorrower();
                if (borrower != null) {
                    System.out.println("\n======== Borrower Information ========");
                    borrower.printInfo();
                    System.out.println("======================================\n");
                } else {
                    System.out.println("\nBorrower not found.\n");
                }
            }

               else if (choice == 4) { // Check Total Fine of Borrower
                Borrower borrower = null;
                
                if(person instanceof Clerk || person instanceof Librarian || person instanceof Admin) {
                    borrower = lib.findBorrower(); // Staff cari borrower lain
                    } else if (person instanceof Borrower) {
                        borrower = (Borrower) person; // Borrower tengok fine sendiri
                        } else {
                            System.out.println("Unauthorized access!");
                            return;
                        }
                        
                        if (borrower != null) {
                            double totalFine = borrower.calculateTotalFine();
                            System.out.println("\nTotal Fine for " + borrower.getName() + " is: RM" + totalFine);
                        } else {
                            System.out.println("Borrower not found.");
                        }


        } else if (choice == 5){

            ArrayList<Book> books = lib.searchForBooks();
            if (books != null)
            {
                input = takeInput(-1,books.size());
                books.get(input).printRequests();
            }

        } else if (choice == 6) {  //Check-out/Borrow Book

            ArrayList<Book> books = lib.searchForBooks();
            if (books != null) {
                input = takeInput(-1,books.size());
                Book b = books.get(input);
                
                Borrower bor = lib.findBorrower();

                if(bor!=null){
                    b.issueBook(bor, (Staff)person);            
                }
            }

        } else if (choice == 7) { //Check-in/Return Book

            Borrower brw = lib.findBorrower();
            if(brw!=null){
                brw.printBorrowedBooks();
                ArrayList<Borrow> borrows = brw.getBorrowedBooks();
                
                if (!borrows.isEmpty()) {
                    input = takeInput(-1,borrows.size());
                    Borrow b = borrows.get(input);
                    
                    b.getBook().returnBook(brw, b, (Staff)person);            
                } else {
                    System.out.println("\nThis borrower " + brw.getName() + " has no book to return.");
                }
                    
            }

        } else if (choice == 8) { //Extended/Renew Borrow Date
            
            Borrower brw = lib.findBorrower();
            if(brw!=null){
                brw.printBorrowedBooks();
                ArrayList<Borrow> borrows = brw.getBorrowedBooks();
                
                if (!borrows.isEmpty()) {
                    input = takeInput(-1,borrows.size());
                    Borrow b = borrows.get(input);
                    
                    borrows.get(input).renewIssuedBook(new java.util.Date());            
                } else {
                    System.out.println("\nThis borrower " + brw.getName() + " has no issued book which can be renewed.");
                }
                    
            }

        } else if (choice == 9) { 
                if(person instanceof Clerk || person instanceof Librarian || person instanceof Admin) {
                    System.out.println("\n======== Add New Borrower ========");
                    System.out.print("Enter name: ");
                     String name = scanner.nextLine();
                    System.out.print("Enter address: ");
                    String address = scanner.nextLine();
                    System.out.print("Enter phone number: ");
                    String phoneNo = scanner.nextLine();
                    
                    Borrower borrower = new Borrower(name, address, phoneNo);
                    lib.addPerson(borrower); 
                    appendUserToFile(borrower, "../users.txt"); 
                    System.out.println("Borrower added successfully!\n");
                
                } else {
                    System.out.println("\nOnly Staff can add new borrowers!\n");
                }
                
            } else if (choice == 10) { // Update Borrower's Info
            System.out.println("\n======== Update Borrower Info ========");
                        Borrower borrower = null;
                        if(person instanceof Clerk || person instanceof Librarian || person instanceof Admin) {
                            borrower = lib.findBorrower(); // Staff boleh cari borrower lain
                            } else if (person instanceof Borrower) {
                                borrower = (Borrower) person; 
                            } else {
                                System.out.println("Unauthorized access!");
                                return;
                            }
                            
                            if (borrower != null) {
                                System.out.println("Current info:");
                                borrower.printInfo();
                                System.out.print("Enter new name (press enter to skip): ");
                                String name = scanner.nextLine();
                                if (!name.isEmpty()) borrower.setName(name);
                                
                                System.out.print("Enter new address (press enter to skip): ");
                                String address = scanner.nextLine();
                                
                                if (!address.isEmpty()) borrower.setAddress(address);
                                System.out.print("Enter new phone number (press enter to skip): ");
                                String phoneNo = scanner.nextLine();
                                if (!phoneNo.isEmpty()) borrower.setPhone(phoneNo);
                                
                                ArrayList<Person> userList = lib.getPersons();
                                saveUsersToFile(userList, "../users.txt"); 
                                System.out.println("Borrower info updated successfully!\n");
                            
                            } else {
                                System.out.println("Borrower not found.");
                                }

        } else if (choice == 11){ // Add/Create new book

            System.out.print("How many book you want to create? : ");
            int bookInput = scanner.nextInt();
            scanner.nextLine();

            for (int i = 0; i < bookInput; i++) {

                System.out.print("Enter Book ID: ");
                String bookID = scanner.nextLine();
                System.out.print("Enter Title: ");
                String title = scanner.nextLine();
                System.out.print("Enter Author: ");
                String author = scanner.nextLine();
                System.out.print("Enter Subject: ");
                String subject = scanner.nextLine();
                System.out.print("Enter Category: ");
                String category = scanner.nextLine();
                System.out.print("Is the book is issued? (Y/N): ");
                String issuedInput = scanner.nextLine();
                boolean isIssued = issuedInput.equalsIgnoreCase("Y");   


                lib.createBook(bookID, title, author, subject, category, isIssued);
                
            }
            
        } else if(choice == 12){ // View all book in library

            lib.viewAllBooks();

        }else if(choice == 13){ // Delete/Remove book from library

            ArrayList<Book> books = lib.searchForBooks();
            
            if (books != null) {
                input = takeInput(-1,books.size());
            
                lib.removeBookfromLibrary(books.get(input));
            }

        } else if (choice == 14) { // Update book details in library

            ArrayList<Book> books = lib.searchForBooks();
            
            if (books!=null) {
                input = takeInput(-1,books.size());
                books.get(input).changeBookInfo();
            }

        } else if (choice == 15) { // Check Personal Info of Clerk
                if (person instanceof Clerk || person instanceof Librarian || person instanceof Admin) {
                    ArrayList<Person> persons = lib.getPersons();
        
                    boolean found = false;
                    System.out.println("\n======= All Clerk Information =======");
                    
                    for (Person p : persons) {
                        if (p instanceof Clerk) {
                            Clerk clerk = (Clerk) p;
                            clerk.printInfo();
                            System.out.println("--------------------------------------");
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("\nNo Clerk found in the system.\n");
                    } else {
                        System.out.println("=========== End of List =============\n");
                    }
                
                } else {
                    System.out.println("\nOnly Staff can view Clerk information.\n");
                }



        } else if (choice == 16) {

            lib.viewHistory();
        }
    }

}
