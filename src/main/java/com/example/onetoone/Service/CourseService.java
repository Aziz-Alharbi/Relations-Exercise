package com.example.onetoone.Service;

import com.example.onetoone.Api.ApiException;
import com.example.onetoone.Model.Course;
import com.example.onetoone.Model.Student;
import com.example.onetoone.Model.Teacher;
import com.example.onetoone.Repository.CourseRepository;
import com.example.onetoone.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public void addCourse(Course course) {
        if (course == null) {
            throw new ApiException("Course is null!");
        }
        courseRepository.save(course);
    }

    public void updateCourse(Integer id, Course course) {
        Course oldCourse = courseRepository.findCourseById(id);
        if (oldCourse == null) {
            throw new ApiException("Course not found!");
        }
        oldCourse.setName(course.getName());
        oldCourse.setTeacher(course.getTeacher());
        courseRepository.save(oldCourse);
    }

    public void deleteCourse(Integer id) {
        Course course = courseRepository.findCourseById(id);
        if (course == null) {
            throw new ApiException("Course not found!");
        }
        courseRepository.delete(course);
    }

    public Course getCourse(Integer id) {
        Course course = courseRepository.findCourseById(id);
        if (course == null) {
            throw new ApiException("Course not found!");
        }
        return course;
    }

    public String getTeacherNameByCourseId(Integer courseId) {
        Course course = courseRepository.findCourseById(courseId);
        if (course == null) {
            throw new ApiException("Course not found!");
        }
        if (course.getTeacher() == null) {
            throw new ApiException("No teacher assigned to this course!");
        }
        return course.getTeacher().getName();
    }

    public List<Student> getStudentsByCourseId(Integer courseId) {
        Course course = courseRepository.findCourseById(courseId);
        if (course == null) {
            throw new ApiException("Course not found!");
        }
        return course.getStudents().stream().toList();
    }

    public void assignCourseToTeacher(Integer courseId, Integer teacherId) {
        Course course = courseRepository.findCourseById(courseId);
        if (course == null) {
            throw new ApiException("Course not found!");
        }

        Teacher teacher = teacherRepository.findTeacherById(teacherId);
        if (teacher == null) {
            throw new ApiException("Teacher not found!");
        }

        course.setTeacher(teacher);
        courseRepository.save(course);
    }


}
