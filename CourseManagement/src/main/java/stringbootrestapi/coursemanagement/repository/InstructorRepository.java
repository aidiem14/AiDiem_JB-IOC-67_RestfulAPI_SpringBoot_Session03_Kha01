package stringbootrestapi.coursemanagement.repository;

import org.springframework.stereotype.Repository;
import stringbootrestapi.coursemanagement.model.entity.Instructor;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {
    private final List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {
        instructors.add(Instructor.builder().id(1L).name("Nguyễn Thị Ái Diễm").email("aidiem@gmail.com").build());
        instructors.add(Instructor.builder().id(2L).name("Trần Thanh Bảo").email("thanhbao@gmail.com").build());
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    //Tìm kiếm giảng viên theo ID
    public Instructor findById(Long id) {
        return instructors.stream().filter(instructor -> instructor.getId().equals(id)).findFirst().orElse(null);
    }
}
