package stringbootrestapi.coursemanagement.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import stringbootrestapi.coursemanagement.model.dto.request.CourseRequest;
import stringbootrestapi.coursemanagement.model.dto.respone.CourseRespone;
import stringbootrestapi.coursemanagement.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<CourseRespone>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @PostMapping
    public ResponseEntity<?> createCourse(@Valid @RequestBody CourseRequest request) {
        try {
            CourseRespone response = courseService.createCourse(request);
            return ResponseEntity.status(201).body(response); // Trả về 201 Created
        } catch (RuntimeException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
}
