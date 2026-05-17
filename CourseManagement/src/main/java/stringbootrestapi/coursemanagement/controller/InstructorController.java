package stringbootrestapi.coursemanagement.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import stringbootrestapi.coursemanagement.model.dto.respone.InstructorRespone;
import stringbootrestapi.coursemanagement.service.InstructorService;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {
    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<List<InstructorRespone>> getAllInstructors() {
        return ResponseEntity.ok(instructorService.getAllInstructors());
    }
}
