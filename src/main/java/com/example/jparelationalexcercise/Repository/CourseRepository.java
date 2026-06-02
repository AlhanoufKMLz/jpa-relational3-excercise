package com.example.jparelationalexcercise.Repository;

import com.example.jparelationalexcercise.Model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {

    Course findCourseById(Integer id);

    @Query("SELECT t.name FROM Teacher t WHERE t.id = (SELECT c.teacher.id FROM Course c WHERE c.id = ?1)")
    String findTeacherName(Integer courseId);
}
