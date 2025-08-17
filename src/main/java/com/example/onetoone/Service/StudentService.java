package com.example.onetoone.Service;

import com.example.onetoone.Api.ApiException;
import com.example.onetoone.Model.Course;
import com.example.onetoone.Model.Student;
import com.example.onetoone.Repository.CourseRepository;
import com.example.onetoone.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public void addStudent(Student student) {
        if (student == null) {
            throw new ApiException("Student is null!");
        }
        studentRepository.save(student);
    }

    public void updateStudent(Integer id, Student student) {
        Student oldStudent = studentRepository.findStudentById(id);
        if (oldStudent == null) {
            throw new ApiException("Student not found!");
        }
        oldStudent.setName(student.getName());
        oldStudent.setAge(student.getAge());
        oldStudent.setMajor(student.getMajor());
        studentRepository.save(oldStudent);
    }

    public void deleteStudent(Integer id) {
        Student student = studentRepository.findStudentById(id);
        if (student == null) {
            throw new ApiException("Student not found!");
        }
        studentRepository.delete(student);
    }

    public Student getStudent(Integer id) {
        Student student = studentRepository.findStudentById(id);
        if (student == null) {
            throw new ApiException("Student not found!");
        }
        return student;
    }

    public void changeStudentMajor(Integer studentId, String newMajor) {
        Student student = studentRepository.findStudentById(studentId);
        if (student == null) {
            throw new ApiException("Student not found!");
        }

        student.setMajor(newMajor);
        student.getCourses().clear(); // drop all enrolled courses

        studentRepository.save(student);
    }

    public void assignStudentToCourse(Integer studentId, Integer courseId) {
        Student student = studentRepository.findStudentById(studentId);
        if (student == null) {
            throw new ApiException("Student not found!");
        }

        Course course = courseRepository.findCourseById(courseId);
        if (course == null) {
            throw new ApiException("Course not found!");
        }

        student.getCourses().add(course);
        course.getStudents().add(student);

        studentRepository.save(student);
    }

}
