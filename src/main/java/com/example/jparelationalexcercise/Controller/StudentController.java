package com.example.jparelationalexcercise.Controller;

import com.example.jparelationalexcercise.Api.ApiResponse;
import com.example.jparelationalexcercise.DTO.IN.StudentDTOIN;
import com.example.jparelationalexcercise.DTO.IN.TeacherDTOIN;
import com.example.jparelationalexcercise.Service.StudentService;
import com.example.jparelationalexcercise.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    //BASIC CRUD ENDPOINTS
    @GetMapping("/get")
    public ResponseEntity<?> getAllStudents(){
        return ResponseEntity.status(200).body(studentService.getAllStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid StudentDTOIN student){
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Integer id, @RequestBody @Valid StudentDTOIN student){
        studentService.updateStudent(id, student);
        return ResponseEntity.status(200).body(new ApiResponse("Student updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Integer id){
        studentService.deleteStudent(id);
        return ResponseEntity.status(200).body(new ApiResponse("Student deleted successfully"));
    }

    @PutMapping("/assign-student-course/{studentId}/{courseId}")
    public ResponseEntity<?> assignStudentToCourse(@PathVariable Integer studentId, @PathVariable Integer courseId){
        studentService.assignStudentToCourse(studentId, courseId);
        return ResponseEntity.status(200).body(new ApiResponse("Student assigned to Course successfully"));
    }

    @PutMapping("/update-major/{studentId}/{major}")
    public ResponseEntity<?> updateMajor(@PathVariable Integer studentId, @PathVariable String major){
        studentService.updateMajor(studentId, major);
        return ResponseEntity.status(200).body(new ApiResponse("Student major updated successfully"));
    }
}
