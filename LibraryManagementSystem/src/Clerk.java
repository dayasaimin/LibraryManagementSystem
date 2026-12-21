public class Clerk extends Staff
{
    private int deskNo;
    private String shift;

    public Clerk(String name, String address, String phoneNum, int salary, int deskNo, String shift) {
        super(name, address, phoneNum, salary);
        this.deskNo = deskNo;
        this.shift = shift;
    }

    @Override
    public void printInfo() {

        super.printInfo();
        System.out.println("Staff Type      : Clerk");
        System.out.println("Desk Number     : " + deskNo);
        System.out.println("Shift     : " + shift);
    }

     @Override
    public String toString() {
        String base = super.toString();
        return base + "," + "Clerk," + salary + "," + deskNo + "," + shift;
    }

    
}
