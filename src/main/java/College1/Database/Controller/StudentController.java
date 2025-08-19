package College1.Database.Controller;

import College1.Database.Entity.Student;
import College1.Database.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping("/addstudent")
    public ResponseEntity<Student> addStudent(@RequestBody Student student){
        studentService.addStudent(student);
        return ResponseEntity.ok(student);
    }
    @GetMapping("/getstudent")
    public ResponseEntity<Optional<Student>> getStudent(@RequestParam("id") String id){
        return ResponseEntity.ok(studentService.getStudent(id));
    }
    @GetMapping("/getall")
    public ResponseEntity<List<Student>> getAllStudent(){
        return ResponseEntity.ok(studentService.getAllStudent()) ;
    }
    @PutMapping("/updatestudent")
    public ResponseEntity<Student> updateStudent(@RequestBody Student student){
        return ResponseEntity.ok(studentService.updateStudent(student));
    }

    @DeleteMapping("/deletestudent")
    public ResponseEntity<Student> deleteStudent(@RequestParam("id") String id){
        return ResponseEntity.ok(studentService.deleteStudent(id));
    }

}
