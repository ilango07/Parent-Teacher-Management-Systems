import com.ptms.entity.Department;
import com.ptms.entity.Parent;
import com.ptms.entity.Student;
import com.ptms.entity.Teacher;
import com.ptms.repository.DepartmentRepository;
import com.ptms.repository.ParentRepository;
import com.ptms.repository.StudentRepository;
import com.ptms.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private ParentRepository parentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if (departmentRepository.count() > 0 ||
                teacherRepository.count() > 0 ||
                studentRepository.count() > 0 ||
                parentRepository.count() > 0) {
            System.out.println("Data already initialized. Skipping...");
            return;
        }

        System.out.println("Initializing dummy data...");

        // ================= DEPARTMENTS =================
        Department math = new Department();
        math.setName("Mathematics");
        math.setDescription("Mathematics Department");
        departmentRepository.save(math);

        Department science = new Department();
        science.setName("Science");
        science.setDescription("Science Department");
        departmentRepository.save(science);

        Department english = new Department();
        english.setName("English");
        english.setDescription("English Department");
        departmentRepository.save(english);

        // ================= PASSWORD =================
        String encodedPassword = passwordEncoder.encode("password123");

        // ================= TEACHERS =================
        Teacher t1 = new Teacher();
        t1.setUsername("teacher1");
        t1.setPassword(encodedPassword);
        t1.setName("John Smith");
        t1.setEmail("teacher1@school.com");
        t1.setDepartment(math);
        teacherRepository.save(t1);

        Teacher t2 = new Teacher();
        t2.setUsername("teacher2");
        t2.setPassword(encodedPassword);
        t2.setName("Jane Doe");
        t2.setEmail("teacher2@school.com");
        t2.setDepartment(science);
        teacherRepository.save(t2);

        Teacher t3 = new Teacher();
        t3.setUsername("teacher3");
        t3.setPassword(encodedPassword);
        t3.setName("Robert Johnson");
        t3.setEmail("teacher3@school.com");
        t3.setDepartment(english);
        teacherRepository.save(t3);

        // ================= STUDENTS =================
        Student s1 = new Student();
        s1.setStudentId("STU001");
        s1.setName("Alice Brown");
        s1.setDepartment(math);
        studentRepository.save(s1);

        Student s2 = new Student();
        s2.setStudentId("STU002");
        s2.setName("Bob Wilson");
        s2.setDepartment(math);
        studentRepository.save(s2);

        Student s3 = new Student();
        s3.setStudentId("STU003");
        s3.setName("Charlie Davis");
        s3.setDepartment(science);
        studentRepository.save(s3);

        Student s4 = new Student();
        s4.setStudentId("STU004");
        s4.setName("Diana Miller");
        s4.setDepartment(science);
        studentRepository.save(s4);

        Student s5 = new Student();
        s5.setStudentId("STU005");
        s5.setName("Emma Taylor");
        s5.setDepartment(english);
        studentRepository.save(s5);

        // ================= PARENTS =================
        Parent p1 = new Parent();
        p1.setUsername("parent1");
        p1.setPassword(encodedPassword);
        p1.setName("Michael Brown");
        p1.setEmail("parent1@example.com");
        p1.getChildren().add(s1);

        Parent p2 = new Parent();
        p2.setUsername("parent2");
        p2.setPassword(encodedPassword);
        p2.setName("Sarah Wilson");
        p2.setEmail("parent2@example.com");
        p2.getChildren().add(s2);
        p2.getChildren().add(s3);

        Parent p3 = new Parent();
        p3.setUsername("parent3");
        p3.setPassword(encodedPassword);
        p3.setName("David Davis");
        p3.setEmail("parent3@example.com");
        p3.getChildren().add(s4);

        Parent p4 = new Parent();
        p4.setUsername("parent4");
        p4.setPassword(encodedPassword);
        p4.setName("Lisa Miller");
        p4.setEmail("parent4@example.com");
        p4.getChildren().add(s5);

        parentRepository.saveAll(Set.of(p1, p2, p3, p4));

        System.out.println("✅ Dummy data initialized successfully!");
        System.out.println("Password for all users: password123");
    }
}
