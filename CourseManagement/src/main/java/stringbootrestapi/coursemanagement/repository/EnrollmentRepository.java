package stringbootrestapi.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import stringbootrestapi.coursemanagement.model.entity.Course;
import stringbootrestapi.coursemanagement.model.entity.Enrollment;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {
    private final List<Enrollment> enrollments =  new ArrayList<>();

    public EnrollmentRepository() {
        Course c1 = Course.builder().id(101L).title("Cấu trúc dữ liệu và Giải thuật").status("ACTIVE").build();
        Course c2 = Course.builder().id(102L).title("Lập trình Hướng đối tượng Java").status("ACTIVE").build();

        enrollments.add(Enrollment.builder().id(1001L).studentName("Trần Văn Bảo").courseId(c1).build());
        enrollments.add(Enrollment.builder().id(1002L).studentName("Lê Hoàng Nam").courseId(c2).build());
    }

    public  List<Enrollment> findAll(){
        return enrollments;
    }
}
