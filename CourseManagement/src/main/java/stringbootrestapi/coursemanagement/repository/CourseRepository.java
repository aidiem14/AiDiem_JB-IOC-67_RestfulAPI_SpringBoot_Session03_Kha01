package stringbootrestapi.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import stringbootrestapi.coursemanagement.model.entity.Course;
import stringbootrestapi.coursemanagement.model.entity.Instructor;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {
    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        Instructor ins1 = Instructor.builder().id(1L).name("Nguyễn Thị Ái Diễm").email("aidiem@gmail.com").build();
        Instructor ins2 = Instructor.builder().id(2L).name("Trần Thanh Bảo").email("thanhbao@gmail.com").build();

        courses.add(Course.builder().id(101L).title("Cấu trúc dữ liệu và Giải thuật").status("ACTIVE").instructorId(ins1).build());
        courses.add(Course.builder().id(102L).title("Lập trình Hướng đối tượng Java").status("ACTIVE").instructorId(ins2).build());
    }

    public List<Course> findAll() {
        return courses;
    }

    //Tìm kiếm khóa học theo ID
    public Course findById(Long Id){
        return courses.stream().filter(c -> c.getId().equals(Id)).findFirst().orElse(null);
    }

    //Tìm kiếm khóa học theo tên
    public Course findByTitle(String title){
        if(title == null) return null;
        return courses.stream().filter(c -> c.getTitle().equalsIgnoreCase(title)).findFirst().orElse(null);
    }
}
