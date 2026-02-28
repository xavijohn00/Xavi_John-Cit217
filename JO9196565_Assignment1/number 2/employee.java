public class employee extends person {

    protected String office;
    protected double salary;
    protected String dateHired;

    public employee(String name, String address, String phoneNum, String email,
        String office, double salary, String dateHired) {

        super(name, address, phoneNum, email);
        this.office = office;
        this.salary = salary;
        this.dateHired = dateHired;
    }

    @Override
    public String toString() {
        return "Employee: " + name;
    }
}