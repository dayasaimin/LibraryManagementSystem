public class Librarian extends Staff {
    private int officeNo;

    public Librarian(String name, String address, String phoneNum, int salary, int officeNo) {
        super(name, address, phoneNum, salary);
        this.officeNo = officeNo;
    }

    @Override
    public void printInfo() {
        
        super.printInfo();
        System.out.println("Staff Type      : Librarian");
        System.out.println("Office Number   : " + officeNo);
    }

    @Override
    public String toString() {
        String base = super.toString();
        return base + "," + "Librarian,"  + salary + "," + officeNo;
    }
}