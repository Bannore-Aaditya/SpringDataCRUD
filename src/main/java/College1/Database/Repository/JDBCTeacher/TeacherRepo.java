package College1.Database.Repository.JDBCTeacher;

import College1.Database.Entity.Teacher;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.Repository;

import java.util.Optional;

public interface TeacherRepo extends Repository<Teacher, String>
{
    Iterable<Teacher> findAll();
    Optional<Teacher> findById(int id);
    Teacher save(Teacher teacher);
}
