package stringbootrestapi.coursemanagement.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stringbootrestapi.coursemanagement.model.dto.request.CourseRequest;
import stringbootrestapi.coursemanagement.model.dto.respone.CourseRespone;
import stringbootrestapi.coursemanagement.model.entity.Course;
import stringbootrestapi.coursemanagement.model.entity.Instructor;
import stringbootrestapi.coursemanagement.repository.CourseRepository;
import stringbootrestapi.coursemanagement.repository.InstructorRepository;
import stringbootrestapi.coursemanagement.service.CourseService;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    @Autowired
    public CourseServiceImpl(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    @Override
    public List<CourseRespone> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(course -> CourseRespone.builder()
                        .id(course.getId())
                        .title(course.getTitle())
                        .status(course.getStatus())
                        .instructorId(course.getInstructorId().getId())
                        .instructorName(course.getInstructorId().getName()) // Map phẳng dữ liệu
                        .build())
                .toList();
    }

    @Override
    public CourseRespone createCourse(CourseRequest request) {
        Course existingCourse = courseRepository.findByTitle(request.getTitle());
        if (existingCourse != null) {
            throw new RuntimeException("Lỗi: Tiêu đề khóa học '" + request.getTitle() + "' đã tồn tại!");
        }

        Instructor instructor = instructorRepository.findById(request.getInstructorId());
        if (instructor == null) {
            throw new RuntimeException("Lỗi: Không tìm thấy Giảng viên với ID " + request.getInstructorId());
        }

        Course courseEntity = Course.builder()
                .id((long) (courseRepository.findAll().size() + 101)) // Tự sinh ID giả lập
                .title(request.getTitle())
                .status(request.getStatus())
                .instructorId(instructor) // Gắn trọn vẹn đối tượng Entity quan hệ
                .build();

        courseRepository.findAll().add(courseEntity); // Lưu vào list giả lập

        // 4. Trả về Response DTO sạch sẽ cho tầng Controller
        return CourseRespone.builder()
                .id(courseEntity.getId())
                .title(courseEntity.getTitle())
                .status(courseEntity.getStatus())
                .instructorId(instructor.getId())
                .instructorName(instructor.getName())
                .build();
    }
}
