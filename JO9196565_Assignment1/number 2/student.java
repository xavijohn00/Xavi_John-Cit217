public class student extends person {

    public static final String FRESHMAN = "Freshman";
    public static final String SOPHOMORE = "Sophomore";
    public static final String JUNIOR = "Junior";
    public static final String SENIOR = "Senior";

    private String status;

    public student(String name, String address, String phoneNum, String email, String status) {
        super(name, address, phoneNum, email);
        this.status = status;
    }

    @Override
    public String toString() {
        return "Student: " + name;
    }
}