package com.example.onetoone.Controller;

import com.example.onetoone.Api.ApiResponse;
import com.example.onetoone.Model.Teacher;
import com.example.onetoone.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/teacher")
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllTeachers() {
        return ResponseEntity.status(200).body(teacherService.getAllTeachers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@Valid @RequestBody Teacher teacher) {
        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher has been added successfully!"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable Integer id, @Valid @RequestBody Teacher teacher) {
        teacherService.updateTeacher(id, teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher has been updated successfully!"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable Integer id) {
        teacherService.deleteTeacher(id);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher has been deleted successfully!"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getTeacher(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(teacherService.getTeacher(id));
    }

    @PutMapping("/assign-address/{teacherId}/{addressId}")
    public ResponseEntity<?> assignAddressToTeacher(@PathVariable Integer teacherId, @PathVariable Integer addressId) {
        teacherService.assignAddressToTeacher(teacherId, addressId);
        return ResponseEntity.status(200).body(new ApiResponse("Address has been assigned to teacher successfully!"));
    }


}
