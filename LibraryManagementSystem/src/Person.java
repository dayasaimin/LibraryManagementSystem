import java.util.ArrayList;

public abstract class Person 
{   
    // protected int id;           // ID of every person related to library
    // protected String name;      // Name of every person related to library
    // protected String address;   // Address of every person related to library
    // protected int phoneNo;      // PhoneNo of every person related to library

    protected int id;
    protected String name;
    protected String address;
    protected String phoneNo;
    
    private static int currentIdNumber = 0;     //This will be unique for every person, since it will be incremented when everytime
                                       //when a person is created

    public Person(String name, String address, String phoneNum)   // para cons.
    {
       
           
        this.id = currentIdNumber++;
        this.name = name;
        this.address = address;
        this.phoneNo = phoneNum;
    }        

    // Printing Info of a Person
    public void printInfo()
    {
        System.out.println("========================================");
        System.out.println("             User Details " + name + "             ");
        System.out.println("========================================");
        System.out.println("User ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone No: " + phoneNo + "\n");
    }
    
    /*---------Setter FUNCs.---------*/
    public void setAddress(String a)
    {
        address = a;
    }
    
    public void setPhone(String p)
    {
        phoneNo = p;
    }
    
    public void setName(String n)
    {
        name = n;
    }
    /*----------------------------*/
    
    /*-------Getter FUNCs.--------*/
    public String getName()
    {
        return name;
    }
    
   
     public String getAddress()
    {
        return address;
    }
     
     public String getPhoneNumber()
    {
        return phoneNo;
    }
    public int getID()
    {
        return id;
    }
    /*---------------------------*/
    
     public static void setIDCount(int n)
    {
        currentIdNumber=n;
    }

    public static Person login(String nameInput, ArrayList<Person> userList) {
        for (Person user : userList) {
            if (user.getName().equals(nameInput)) {
                return user;
            }
        }
        System.out.println("Login failed!");
        return null;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + address + "," + phoneNo;
    }
} // Person Class Closed