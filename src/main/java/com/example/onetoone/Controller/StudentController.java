package com.example.onetoone.Controller;

import com.example.onetoone.Api.ApiResponse;
import com.example.onetoone.Model.Course;
import com.example.onetoone.Model.Student;
import com.example.onetoone.Model.Teacher;
import com.example.onetoone.Service.CourseService;
import com.example.onetoone.Service.StudentService;
import com.example.onetoone.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/student")
public class StudentController {

    private final StudentService studentService;


    @GetMapping("/getAll")
    public ResponseEntity<?> getAllStudents() {
        return ResponseEntity.status(200).body(studentService.getAllStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@Valid @RequestBody Student student) {
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student has been added successfully!"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Integer id, @Valid @RequestBody Student student) {
        studentService.updateStudent(id, student);
        return ResponseEntity.status(200).body(new ApiResponse("Student has been updated successfully!"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudent(id);
        return ResponseEntity.status(200).body(new ApiResponse("Student has been deleted successfully!"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getStudent(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(studentService.getStudent(id));
    }

    @PutMapping("/change-major/{id}/{newMajor}")
    public ResponseEntity<?> changeStudentMajor(@PathVariable Integer id, @PathVariable String newMajor) {
        studentService.changeStudentMajor(id, newMajor);
        return ResponseEntity.status(200).body(new ApiResponse("Student major changed and courses dropped successfully!"));
    }

    @PutMapping("/assign/{studentId}/{courseId}")
    public ResponseEntity<?> assignStudentToCourse(@PathVariable Integer studentId, @PathVariable Integer courseId) {
        studentService.assignStudentToCourse(studentId, courseId);
        return ResponseEntity.status(200).body(new ApiResponse("Student has been assigned to course successfully!"));
    }
}
