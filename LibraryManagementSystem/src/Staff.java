public class Staff extends Person
{
    protected int salary;

    public Staff(String name, String address, String phoneNum, int salary)
    {
        super(name, address, phoneNum);
        this.salary = salary;
    }

    @Override
    public void printInfo()
    {
        super.printInfo();
        System.out.println("Salary: " + salary);
    } 
}
