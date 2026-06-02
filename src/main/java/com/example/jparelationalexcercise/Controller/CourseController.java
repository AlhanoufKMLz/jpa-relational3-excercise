package com.example.jparelationalexcercise.Controller;

import com.example.jparelationalexcercise.Api.ApiResponse;
import com.example.jparelationalexcercise.DTO.IN.CourseDTOIN;
import com.example.jparelationalexcercise.Service.CourseService;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    //BASIC CRUD ENDPOINTS
    @GetMapping("/get")
    public ResponseEntity<?> getAllCourses(){
        return ResponseEntity.status(200).body(courseService.getAllCourses());
    }

    @PostMapping("/add/{teacherId}")
    public ResponseEntity<?> addCourse(@PathVariable Integer teacherId, @RequestBody @Valid CourseDTOIN course){
        courseService.addCourse(teacherId, course);
        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer id, @RequestBody @Valid CourseDTOIN course){
        courseService.updateCourse(id, course);
        return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer id){
        courseService.deleteCourse(id);
        return ResponseEntity.status(200).body(new ApiResponse("Address deleted successfully"));
    }


    //EXTRA ENDPOINTS
    @GetMapping("/get-teacher-name/{courseId}")
    public ResponseEntity<?> getTeacherName(@PathVariable Integer courseId){
        return ResponseEntity.status(200).body(new ApiResponse(courseService.getTeacherName(courseId)));
    }

    @GetMapping("/get-students/{courseId}")
    public ResponseEntity<?> getStudentsList(@PathVariable Integer courseId){
        return ResponseEntity.status(200).body(courseService.getStudentsList(courseId));
    }
}
