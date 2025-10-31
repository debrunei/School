import org.school.model.*;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Teacher t1 = ...
        Student student1 = new Student("Jeff", "Bob", Gradelevel.JUNIOR);
        Student student2 = new Student("Alice", "Bob", Gradelevel.SENIOR);
        Teacher teacher1 = new Teacher("Jeff", "Smith", Subject.MATH);

        ContactInfo student1Contact = new ContactInfo("The@gmail.com", "317555555");
        System.out.println(student1Contact);
        ContactInfo student2Contact = new ContactInfo("Azulblacnco@gmail.com", "3176363263");
        System.out.println(student2Contact);
        ContactInfo teacher1Contact = new ContactInfo("Ahhhhhhhcomo@gmail.com", "3172222222");
        System.out.println(teacher1Contact);

        // Print each enrollment summary.
        Enrollment student1enrollment = new Enrollment(student1, Status.ACTIVE, "10/31/2025");
        System.out.println(student1enrollment);
        Enrollment student2enrollment = new Enrollment(student2, Status.ACTIVE, "10/31/2025");
        System.out.println(student2enrollment);
        Enrollment teacher1enrollment = new Enrollment(teacher1, Status.ACTIVE, "10/31/2025");
        System.out.println(teacher1enrollment);

    }
}
