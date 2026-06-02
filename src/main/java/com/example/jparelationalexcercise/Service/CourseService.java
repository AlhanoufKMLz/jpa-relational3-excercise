package com.example.jparelationalexcercise.Service;

import com.example.jparelationalexcercise.Api.ApiException;
import com.example.jparelationalexcercise.DTO.IN.CourseDTOIN;
import com.example.jparelationalexcercise.DTO.OUT.CourseDTOOUT;
import com.example.jparelationalexcercise.DTO.OUT.StudentDTOOUT;
import com.example.jparelationalexcercise.Model.Course;
import com.example.jparelationalexcercise.Model.Student;
import com.example.jparelationalexcercise.Model.Teacher;
import com.example.jparelationalexcercise.Repository.CourseRepository;
import com.example.jparelationalexcercise.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Currency;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final ModelMapper modelMapper;
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;


    //BASIC CRUD
    public List<CourseDTOOUT> getAllCourses(){
        List<CourseDTOOUT> address = new ArrayList<>();
        for(Course c: courseRepository.findAll()){
            address.add(modelMapper.map(c, CourseDTOOUT.class));
        }
        return address;
    }

    public void addCourse(Integer teacherId, CourseDTOIN courseDTOIN){
        Teacher teacher = checkTeacher(teacherId);
        Course course = modelMapper.map(courseDTOIN, Course.class);
        course.setTeacher(teacher);
        courseRepository.save(course);
    }

    public void updateCourse(Integer id, CourseDTOIN courseDTOIN){
        Course oldCourse = checkCourse(id);

        oldCourse.setName(courseDTOIN.getName());

        courseRepository.save(oldCourse);
    }

    public void deleteCourse(Integer id) {
        Course course = checkCourse(id);
        courseRepository.delete(course);
    }


    //EXTRA ENDPOINTS
    public String getTeacherName(Integer courseId){
        checkCourse(courseId);
        return courseRepository.findTeacherName(courseId);
    }

    public List<StudentDTOOUT> getStudentsList(Integer courseId){
        Course course = checkCourse(courseId);

        List<StudentDTOOUT> students = new ArrayList<>();
        for(Student s: course.getStudents()){
            students.add(modelMapper.map(s, StudentDTOOUT.class));
        }

        if(students.isEmpty()) throw new ApiException("No students found in this course");

        return students;
    }


    //HELPER METHODS
    private Teacher checkTeacher(Integer id){
        Teacher teacher = teacherRepository.findTeacherById(id);
        if(teacher == null) throw new ApiException("Teacher not found"); //check teacher

        return teacher;
    }

    private Course checkCourse(Integer id){
        Course course = courseRepository.findCourseById(id);
        if(course == null) throw new ApiException("Course profile not found"); //check course

        return course;
    }
}
