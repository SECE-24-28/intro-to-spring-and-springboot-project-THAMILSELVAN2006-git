package com.example.courseapi.controller;

import com.example.courseapi.model.Course;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    List<Course> courseList = new ArrayList<>();

    // Constructor with static data
    public CourseController() {

        courseList.add(new Course("CS101", "Java", 4));
        courseList.add(new Course("CS102", "Python", 3));
        courseList.add(new Course("CS103", "DBMS", 4));
        courseList.add(new Course("CS104", "Spring Boot", 5));
        courseList.add(new Course("CS105", "Cloud Computing", 3));
    }

    // 1. Get all courses
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {

        return ResponseEntity.ok(courseList);
    }

    // 2. Get course using PathVariable
    @GetMapping("/{code}")
    public ResponseEntity<Course> getCourseByCode(
            @PathVariable String code) {

        for (Course c : courseList) {

            if (c.getCourseCode().equalsIgnoreCase(code)) {

                return ResponseEntity.ok(c);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // 3. Get course using RequestParam
    @GetMapping("/search")
    public ResponseEntity<Course> searchCourse(
            @RequestParam String code) {

        for (Course c : courseList) {

            if (c.getCourseCode().equalsIgnoreCase(code)) {

                return ResponseEntity.ok(c);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // 4. Add new course
    @PostMapping
    public ResponseEntity<String> addCourse(
            @RequestBody Course course) {

        courseList.add(course);

        return ResponseEntity.ok("Course Added Successfully");
    }

    // 5. Update course
    @PutMapping("/{code}")
    public ResponseEntity<String> updateCourse(
            @PathVariable String code,
            @RequestBody Course updatedCourse) {

        for (Course c : courseList) {

            if (c.getCourseCode().equalsIgnoreCase(code)) {

                c.setSubjectName(updatedCourse.getSubjectName());
                c.setCredits(updatedCourse.getCredits());

                return ResponseEntity.ok("Course Updated");
            }
        }

        return ResponseEntity.notFound().build();
    }

    // 6. Delete course
    @DeleteMapping("/{code}")
    public ResponseEntity<String> deleteCourse(
            @PathVariable String code) {

        for (Course c : courseList) {

            if (c.getCourseCode().equalsIgnoreCase(code)) {

                courseList.remove(c);

                return ResponseEntity.ok("Course Deleted");
            }
        }

        return ResponseEntity.notFound().build();
    }
}
