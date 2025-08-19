package College1.Database.Repository;

import College1.Database.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepo extends JpaRepository<Student,Long> {
    public Student findStudentByName(String name);
}
