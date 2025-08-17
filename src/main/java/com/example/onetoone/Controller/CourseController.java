package com.example.onetoone.Controller;

import com.example.onetoone.Api.ApiResponse;
import com.example.onetoone.Model.Course;
import com.example.onetoone.Model.Teacher;
import com.example.onetoone.Service.CourseService;
import com.example.onetoone.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/course")
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllCourses() {
        return ResponseEntity.status(200).body(courseService.getAllCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@Valid @RequestBody Course course) {
        courseService.addCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("Course has been added successfully!"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer id, @Valid @RequestBody Course course) {
        courseService.updateCourse(id, course);
        return ResponseEntity.status(200).body(new ApiResponse("Course has been updated successfully!"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer id) {
        courseService.deleteCourse(id);
        return ResponseEntity.status(200).body(new ApiResponse("Course has been deleted successfully!"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getCourse(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(courseService.getCourse(id));
    }

    @GetMapping("/teacher-name/{courseId}")
    public ResponseEntity<?> getTeacherName(@PathVariable Integer courseId) {
        return ResponseEntity.status(200).body(courseService.getTeacherNameByCourseId(courseId));
    }

    @GetMapping("/students/{courseId}")
    public ResponseEntity<?> getStudentsByCourse(@PathVariable Integer courseId) {
        return ResponseEntity.status(200).body(courseService.getStudentsByCourseId(courseId));
    }

    @PutMapping("/assign/{courseId}/{teacherId}")
    public ResponseEntity<?> assignCourseToTeacher(@PathVariable Integer courseId, @PathVariable Integer teacherId) {
        courseService.assignCourseToTeacher(courseId, teacherId);
        return ResponseEntity.status(200).body(new ApiResponse("Course has been assigned to teacher successfully!"));
    }
}
