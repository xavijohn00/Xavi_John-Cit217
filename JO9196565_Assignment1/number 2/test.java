public class test {
public static void main(String[] args) {

person p = new person(
        "John Doe",
        "Castries",
        "1234567",
        "john@email.com"
        );

        student s = new student(
        "Anna James",
        "Vieux Fort",
        "7654321",
        "anna@email.com",
        student.FRESHMAN
        );

        employee e = new employee(
        "Mark Smith",
        "Gros Islet",
        "1112222",
        "mark@email.com",
        "Office 1",
        50000,
        "01-01-2023"
        );

        faculty f = new faculty(
        "Dr. Brown",
        "Soufriere",
        "3334444",
        "brown@email.com",
        "Office 2",
        70000,
        "02-02-2020",
        "9am-12pm",
        "Professor"
        );

        staff st = new staff(
        "Lisa White",
        "Dennery",
        "5556666",
        "lisa@email.com",
        "Office 3",
        40000,
        "03-03-2022",
        "Administrator"
        );

        System.out.println(p);
        System.out.println(s);
        System.out.println(e);
        System.out.println(f);
        System.out.println(st);
}
}