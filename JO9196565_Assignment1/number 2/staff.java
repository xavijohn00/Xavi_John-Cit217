public class staff extends employee {

    private String title;

    public staff(String name, String address, String phoneNum, String email,
    String office, double salary, String dateHired,
    String title) {

    super(name, address, phoneNum, email, office, salary, dateHired);
    this.title = title;
    }

    @Override
    public String toString() {
        return "Staff: " + name;
    }
}