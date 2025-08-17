package com.example.onetoone.Service;


import com.example.onetoone.Api.ApiException;
import com.example.onetoone.DTO.TeacherDTO;
import com.example.onetoone.Model.Address;
import com.example.onetoone.Model.Teacher;
import com.example.onetoone.Repository.AddressRepository;
import com.example.onetoone.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final AddressRepository addressRepository;

    public List<TeacherDTO> getAllTeachers(){

        List<Teacher> teachers = teacherRepository.findAll();
        List<TeacherDTO> newTeachers = new ArrayList<>();


        for(Teacher x : teachers){
            TeacherDTO teacherDTO = new TeacherDTO(x.getName());
            newTeachers.add(teacherDTO);
        }
        return newTeachers;
    }


    public void addTeacher(Teacher teacher) {
        if (teacher == null) {
            throw new ApiException("Teacher is null!");
        }
        teacherRepository.save(teacher);
    }

    public void updateTeacher(Integer id, Teacher teacher) {
        Teacher oldTeacher = teacherRepository.findTeacherById(id);
        if (oldTeacher == null) {
            throw new ApiException("Teacher not found!");
        }
        oldTeacher.setName(teacher.getName());
        oldTeacher.setAge(teacher.getAge());
        oldTeacher.setEmail(teacher.getEmail());
        oldTeacher.setSalary(teacher.getSalary());
        teacherRepository.save(oldTeacher);
    }

    public void deleteTeacher(Integer id) {
        Teacher teacher = teacherRepository.findTeacherById(id);
        if (teacher == null) {
            throw new ApiException("Teacher not found!");
        }
        teacherRepository.delete(teacher);
    }

    public Teacher getTeacher(Integer id) {
        Teacher teacher = teacherRepository.findTeacherById(id);
        if (teacher == null) {
            throw new ApiException("Teacher not found!");
        }
        return teacher;
    }

    public void assignAddressToTeacher(Integer teacherId, Integer addressId) {
        Teacher teacher = teacherRepository.findTeacherById(teacherId);
        if (teacher == null) {
            throw new ApiException("Teacher not found!");
        }

        Address address = addressRepository.findAddressById(addressId);
        if (address == null) {
            throw new ApiException("Address not found!");
        }

        teacher.setAddress(address);
        address.setTeacher(teacher);

        teacherRepository.save(teacher);
    }


}
