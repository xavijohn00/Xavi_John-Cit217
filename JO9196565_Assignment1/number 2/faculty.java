public class faculty extends employee {

    private String officeHours;
    private String rank;

    public faculty(String name, String address, String phoneNum, String email,
    String office, double salary, String dateHired,
    String officeHours, String rank) {

        super(name, address, phoneNum, email, office, salary, dateHired);
        this.officeHours = officeHours;
        this.rank = rank;
    }

    @Override
    public String toString() {
        return "Faculty: " + name;
    }
}