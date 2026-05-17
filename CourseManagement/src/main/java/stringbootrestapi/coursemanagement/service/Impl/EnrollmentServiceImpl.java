package stringbootrestapi.coursemanagement.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stringbootrestapi.coursemanagement.model.dto.request.EnrollmentRequest;
import stringbootrestapi.coursemanagement.model.dto.respone.EnrollmentRespone;
import stringbootrestapi.coursemanagement.model.entity.Course;
import stringbootrestapi.coursemanagement.model.entity.Enrollment;
import stringbootrestapi.coursemanagement.repository.CourseRepository;
import stringbootrestapi.coursemanagement.repository.EnrollmentRepository;
import stringbootrestapi.coursemanagement.service.EnrollmentService;

import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public List<EnrollmentRespone> getAllEnrollments() {
        return enrollmentRepository.findAll().stream()
                .map(en -> EnrollmentRespone.builder()
                        .id(en.getId())
                        .studentName(en.getStudentName())
                        .courseId(en.getCourseId().getId())
                        .courseTitle(en.getCourseId().getTitle())
                        .build())
                .toList();
    }

    @Override
    public EnrollmentRespone createEnrollment(EnrollmentRequest request) {
        Course course = courseRepository.findById(request.getCourseId());
        if (course == null) {
            throw new RuntimeException("Lỗi: Không tìm thấy Khóa học với ID " + request.getCourseId());
        }

        Enrollment enrollment = Enrollment.builder()
                .id((long) (enrollmentRepository.findAll().size() + 1001))
                .studentName(request.getStudentName())
                .courseId(course)
                .build();

        enrollmentRepository.findAll().add(enrollment);

        return EnrollmentRespone.builder()
                .id(enrollment.getId())
                .studentName(enrollment.getStudentName())
                .courseId(course.getId())
                .courseTitle(course.getTitle())
                .build();
    }
}
