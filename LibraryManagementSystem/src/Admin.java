public class Admin extends Staff
{
    private String adminRole;
    private String jobDescription;

    public Admin(String name, String address, String phoneNum, int salary, String adminRole, String jobDescription) {
        super(name, address, phoneNum, salary);
        this.adminRole = adminRole;
        this.jobDescription = jobDescription;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Staff Type      : Admin");
        System.out.println("Role      : " + adminRole);
        System.out.println("Job Description      : " + jobDescription);
    }

    @Override
    public String toString() {
        String base = super.toString();
        return  base + "," + "Admin," + salary + "," + adminRole + "," + jobDescription;
    }
}