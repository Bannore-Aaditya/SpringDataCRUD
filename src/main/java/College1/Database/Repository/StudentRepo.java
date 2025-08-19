package College1.Database.Repository;

import College1.Database.Entity.Student;
//import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

//public interface StudentRepo extends JpaRepository<Student,Long> {
//    public Student findStudentByName(String name);
//}

public interface StudentRepo extends MongoRepository<Student,String> {
    public Student findStudentByName(String name);
}
