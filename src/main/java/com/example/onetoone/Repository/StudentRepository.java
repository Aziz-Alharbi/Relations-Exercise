package com.example.onetoone.Repository;

import com.example.onetoone.Model.Student;
import com.example.onetoone.Model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    Student findStudentById(Integer id);
}
