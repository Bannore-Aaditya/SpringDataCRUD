package College1.Database.Controller;

import College1.Database.Entity.Teacher;
import College1.Database.Service.JDBCTeacherService.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
    @Autowired
    TeacherService teacherService;

    public TeacherController(TeacherService teacherService){
        this.teacherService = teacherService;
    }

    @PostMapping("/addteacher")
    public ResponseEntity<Teacher> addTeacher(@RequestBody Teacher teacher){
        teacherService.save(teacher);
        return ResponseEntity.ok(teacher);
    }
    @GetMapping("/getteacher")
    public ResponseEntity<Optional<Teacher>> getTeacher(@RequestParam("id") int id){
        return ResponseEntity.ok(teacherService.findById(id));
    }
    @GetMapping("/getall")
    public ResponseEntity<List<Teacher>> getAllTeacher(){
        return ResponseEntity.ok(teacherService.findAll()) ;
    }
    @PutMapping("/updateteacher")
    public ResponseEntity<Teacher> updateTeacher(@RequestBody Teacher teacher){
        return ResponseEntity.ok(teacherService.update(teacher, teacher.getId()));
    }

    @DeleteMapping("/deleteteacher")
    public ResponseEntity<Optional<Teacher>> deleteTeacher(@RequestParam("id") int id){
        return ResponseEntity.ok(teacherService.delete(id));
    }
}
