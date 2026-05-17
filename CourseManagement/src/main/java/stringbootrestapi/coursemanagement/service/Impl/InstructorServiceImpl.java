package stringbootrestapi.coursemanagement.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stringbootrestapi.coursemanagement.model.dto.respone.InstructorRespone;
import stringbootrestapi.coursemanagement.repository.EnrollmentRepository;
import stringbootrestapi.coursemanagement.repository.InstructorRepository;
import stringbootrestapi.coursemanagement.service.InstructorService;

import java.util.List;

@Service
public class InstructorServiceImpl implements InstructorService {
    private final InstructorRepository instructorRepository;

    @Autowired
    public InstructorServiceImpl(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    @Override
    public List<InstructorRespone> getAllInstructors() {
        return instructorRepository.findAll().stream()
                .map(ins -> InstructorRespone.builder()
                        .id(ins.getId())
                        .name(ins.getName())
                        .email(ins.getEmail())
                        .build())
                .toList();
    }
}
