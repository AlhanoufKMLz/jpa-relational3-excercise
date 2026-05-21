package com.example.jparelationalexcercise.Service;

import com.example.jparelationalexcercise.Api.ApiException;
import com.example.jparelationalexcercise.DTO.IN.TeacherDTOIN;
import com.example.jparelationalexcercise.DTO.OUT.TeacherDTOOUT;
import com.example.jparelationalexcercise.Model.Teacher;
import com.example.jparelationalexcercise.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final ModelMapper modelMapper;
    private final TeacherRepository teacherRepository;


    //BASIC CRUD
    public List<TeacherDTOOUT> getAllTeachers(){
        List<TeacherDTOOUT> teachers = new ArrayList<>();

        for(Teacher t: teacherRepository.findAll()){
            teachers.add(modelMapper.map(t, TeacherDTOOUT.class));
        }
        return teachers;
    }

    public void addTeacher(TeacherDTOIN teacherDTOIN){
        Teacher teacher = modelMapper.map(teacherDTOIN, Teacher.class);
        teacherRepository.save(teacher);
    }

    public void updateTeacher(Integer id, TeacherDTOIN teacherDTOIN){
        Teacher oldTeacher = checkTeacher(id);

        oldTeacher.setName(teacherDTOIN.getName());
        oldTeacher.setAge(teacherDTOIN.getAge());
        oldTeacher.setEmail(teacherDTOIN.getEmail());
        oldTeacher.setSalary(teacherDTOIN.getSalary());
        teacherRepository.save(oldTeacher);
    }

    public void deleteTeacher(Integer id){
        Teacher teacher = checkTeacher(id);

        teacherRepository.delete(teacher);
    }


    //EXTRA ENDPOINTS
    public TeacherDTOOUT getTeacherDetails(Integer id){
        return modelMapper.map(checkTeacher(id), TeacherDTOOUT.class);
    }


    //HELPER METHODS
    private Teacher checkTeacher(Integer id){
        Teacher teacher = teacherRepository.findTeacherById(id);
        if(teacher == null) throw new ApiException("Teacher not found"); //check teacher

        return teacher;
    }
}
