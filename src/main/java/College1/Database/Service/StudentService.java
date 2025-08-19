package College1.Database.Service;

import College1.Database.Entity.Student;
import College1.Database.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public void addStudent(Student student) {
        studentRepo.save(student);
    }

    public Optional<Student> getStudent(String id){
        return studentRepo.findById(id);
    }
    public Student getStudentName(String name){
        return studentRepo.findStudentByName(name);
    }

    public List<Student> getAllStudent(){
        return studentRepo.findAll();
    }

    public Student updateStudent(Student student){
        return studentRepo.save(student);
    }

    public Student deleteStudent(String id){
        Optional<Student> student = studentRepo.findById(id);
        studentRepo.deleteById(id);
        return student.orElse(null);
    }

}
