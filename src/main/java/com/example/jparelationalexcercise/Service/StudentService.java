package com.example.jparelationalexcercise.Service;

import com.example.jparelationalexcercise.Api.ApiException;
import com.example.jparelationalexcercise.DTO.IN.StudentDTOIN;
import com.example.jparelationalexcercise.DTO.OUT.StudentDTOOUT;
import com.example.jparelationalexcercise.Model.Course;
import com.example.jparelationalexcercise.Model.Student;
import com.example.jparelationalexcercise.Repository.CourseRepository;
import com.example.jparelationalexcercise.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final ModelMapper modelMapper;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    //BASIC CRUD
    public List<StudentDTOOUT> getAllStudents(){
        List<StudentDTOOUT> students = new ArrayList<>();

        for(Student s: studentRepository.findAll()){
            students.add(modelMapper.map(s, StudentDTOOUT.class));
        }
        return students;
    }

    public void addStudent(StudentDTOIN studentDTOIN){
        Student student = modelMapper.map(studentDTOIN, Student.class);
        studentRepository.save(student);
    }

    public void updateStudent(Integer id, StudentDTOIN studentDTOIN){
        Student oldStudent = checkStudent(id);

        oldStudent.setName(studentDTOIN.getName());
        oldStudent.setAge(studentDTOIN.getAge());
        oldStudent.setMajor(studentDTOIN.getMajor());
        studentRepository.save(oldStudent);
    }

    public void deleteStudent(Integer id){
        Student student = checkStudent(id);

        studentRepository.delete(student);
    }


    //EXTRA ENDPOINTS
    public void assignStudentToCourse(Integer studentId, Integer courseId){
        Student student = checkStudent(studentId);
        Course course = checkCourse(courseId);

        student.getCourses().add(course);
        course.getStudents().add(student);

        studentRepository.save(student);
        courseRepository.save(course);
    }

    public void updateMajor(Integer studentId, String newMajor){
        Student student = checkStudent(studentId);
        student.setMajor(newMajor);

        Set<Course> courses = student.getCourses();
        for(Course c: courses){
            c.setStudents(null);
            courseRepository.save(c);
        }

        student.setCourses(null);
        studentRepository.save(student);
    }


    //HELPER METHODS
    private Student checkStudent(Integer id){
        Student student = studentRepository.findStudentById(id);
        if(student == null) throw new ApiException("Student not found"); //check student

        return student;
    }

    private Course checkCourse(Integer id){
        Course course = courseRepository.findCourseById(id);
        if(course == null) throw new ApiException("Course not found"); //check course

        return course;
    }
}
